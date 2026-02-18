package com.chameleonglobal.chameleonsetsearchengine.service;

import com.chameleonglobal.chameleonsetsearchengine.domain.LibraryCommons;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.Constants;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.Rate;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.DailyTourDetailsRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.DailyTourAvailAsyncWithPaginationResponse;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy.CancellationPolicyRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SearchAvailRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail.TransferAvailRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.*;
import com.chameleonglobal.chameleonsetsearchengine.domain.redis.Money;
import com.chameleonglobal.chameleonsetsearchengine.exception.ChameleonException;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyComRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyintegratorCinRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.CompanyuserCouRepository;
import com.chameleonglobal.chameleonsetsearchengine.repository.SuppliercitySciRepository;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.HtmlUtils;
import reactor.core.publisher.Mono;

import java.io.StringReader;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

@Service
@Slf4j
public class ChameleonTransferService extends MainChameleonService {

    private final CalculatePrice calculatePrice;

    protected ChameleonTransferService(CompanyintegratorCinRepository companyintegratorCinRepository, WebClient.Builder webClientBuilder, SuppliercitySciRepository suppliercitySciRepository, CompanyComRepository companyComRepository, CompanyuserCouRepository companyuserCouRepository, CalculatePrice calculatePrice) {
        super(companyintegratorCinRepository, webClientBuilder, suppliercitySciRepository, companyComRepository, companyuserCouRepository);
        this.calculatePrice = calculatePrice;
    }

    private String buildTransferAvailRequest(DefaultRecord.TransferRequest transferRequest) {
        StringBuilder paxListXml = new StringBuilder();
        if (transferRequest.passengers().adults() > 0) {
            for (int paxADT = 1; paxADT <= transferRequest.passengers().adults(); paxADT++) {
                paxListXml.append(String.format("""
                        <Pax Id="%s" PaxType="%s">
                            <Age>30</Age>
                            <Nationality>?</Nationality>
                            <BirthDateDay>0</BirthDateDay>
                            <BirthDateMonth>0</BirthDateMonth>
                            <BirthDateYear>0</BirthDateYear>
                        </Pax>
                        """, (paxADT - 1), "AD"));
            }
        }

        if (transferRequest.passengers().children() > 0) {
            for (int paxCHD = 1; paxCHD <= transferRequest.passengers().children(); paxCHD++) {
                paxListXml.append(String.format("""
                        <Pax Id="%s" PaxType="%s">
                            <Age>11</Age>
                            <Nationality>?</Nationality>
                            <BirthDateDay>0</BirthDateDay>
                            <BirthDateMonth>0</BirthDateMonth>
                            <BirthDateYear>0</BirthDateYear>
                        </Pax>
                        """, (paxCHD - 1), "CH"));
            }
        }

        StringBuilder availDataXml = new StringBuilder();
        availDataXml.append(createAvailData(transferRequest.routes().get(0), "IN"));

        if (transferRequest.routes().size() > 1)
            availDataXml.append(createAvailData(transferRequest.routes().get(1), "OUT"));

        return String.format("""
                        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:web="http://webservice.chameleonws.com/">
                            <soapenv:Header/>
                            <soapenv:Body>
                                <web:TransferAvail>
                                    <TransferAvailRQ>
                                        <Login User="%s" Password="%s" PasswordEncrypted="true" CmsUser="true"/>
                                        <Currency>%s</Currency>
                                        <FilterOption>
                                            <Language code="%s"/>
                                            <ReturnOnlyFirstRoom>false</ReturnOnlyFirstRoom>
                                            <ReturnOnlyFirstPicture>false</ReturnOnlyFirstPicture>
                                            <MergeHotel>false</MergeHotel>
                                            <DisneyCalendar>false</DisneyCalendar>
                                            <NewPackageSummary>false</NewPackageSummary>
                                            <SearchWithoutIntegrations>false</SearchWithoutIntegrations>
                                            <ReturnOnlyClientsToApprove>false</ReturnOnlyClientsToApprove>
                                            <ReturnClientSimpleList>false</ReturnClientSimpleList>
                                            <ReturnProductDetails>false</ReturnProductDetails>
                                            <CacheProcess>false</CacheProcess>
                                        </FilterOption>
                                        <IsRecursiveProcess>false</IsRecursiveProcess>
                                        <Enable>false</Enable>
                                        <DontSendEmail>false</DontSendEmail>
                                        <PaxList>
                                            %s
                                        </PaxList>
                                        %s
                                    </TransferAvailRQ>
                                </web:TransferAvail>
                            </soapenv:Body>
                        </soapenv:Envelope>
                        """,
                this.chameleonConnectionParameters.username(),
                this.chameleonConnectionParameters.password(),
                this.companyintegratorCin.getCompanyCom().getComSalesCurrency(),
                transferRequest.language().code,
                paxListXml,
                availDataXml
        ).trim();
    }

    private String createAvailData(DefaultRecord.Route route, String type) {
        return String.format("""
                        <AvailData Type="%s">
                            <ServiceDate>%sT00:00:00-04:00</ServiceDate>
                            <PickupLocation>
                                <Country Code="%s">
                                    <Name>%s</Name>
                                </Country>
                                <Name>%s</Name>
                                <SupplierLocationCode>%s</SupplierLocationCode>
                                <LocationType Code="%s">
                                    <Description>%s</Description>
                                    <Type>%s</Type>
                                </LocationType>
                                <Address></Address>
                                <Latitude>%s</Latitude>
                                <Longitude>%s</Longitude>
                            </PickupLocation>
                            <DestinationLocation>
                                <Country Code="%s">
                                    <Name>%s</Name>
                                </Country>
                                <Name>%s</Name>
                                <SupplierLocationCode>%s</SupplierLocationCode>
                                <LocationType Code="%s">
                                    <Description>%s</Description>
                                    <Type>%s</Type>
                                </LocationType>
                                <Address></Address>
                                <Latitude>%s</Latitude>
                                <Longitude>%s</Longitude>
                            </DestinationLocation>
                            <PickupHour>%s</PickupHour>
                            <PickupMinite>%s</PickupMinite>
                            <JourneyType>TRANSFER_TO_PREPOINT</JourneyType>
                        </AvailData>
                        """,
                type,
                route.date().toLocalDate().toString(),
                route.pickup().country().code(),
                route.pickup().country().name(),
                HtmlUtils.htmlEscape(route.pickup().location().name()),
                route.pickup().location().code(),
                route.pickup().location().type().code,
                HtmlUtils.htmlEscape(route.pickup().location().name()),
                route.pickup().location().type().code,
                route.pickup().location().latitude(),
                route.pickup().location().longitude(),
                route.drop_off().country().code(),
                route.drop_off().country().name(),
                HtmlUtils.htmlEscape(route.drop_off().location().name()),
                route.drop_off().location().code(),
                route.drop_off().location().type().code,
                HtmlUtils.htmlEscape(route.drop_off().location().name()),
                route.drop_off().location().type().code,
                route.drop_off().location().latitude(),
                route.drop_off().location().longitude(),
                route.date().getHour(),
                route.date().getMinute());
    }

    @Override
    public TransferAvailRS searchTransfer(DefaultRecord.TransferRequest transferRequest) throws Exception {
        loadAllConfig(null);

        Mono<com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail.SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                .uri("/AvailTransactions")
                .contentType(MediaType.TEXT_XML)
                .bodyValue(buildTransferAvailRequest(transferRequest))
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                .bodyToMono(String.class)
                .map(xmlString -> {
                    try {
                        // Use JAXB or other XML parser to convert the XML string to your object
                        JAXBContext jaxbContext = JAXBContext.newInstance(com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail.SoapEnvelope.class);
                        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                        StringReader reader = new StringReader(xmlString);
                        return (com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail.SoapEnvelope) unmarshaller.unmarshal(reader);
                    } catch (JAXBException e) {
                        throw new RuntimeException("Failed to parse XML response", e);
                    }
                })
                .onErrorMap(UnknownHostException.class, throwable -> new RuntimeException("Cannot connect to " + this.chameleonConnectionParameters.URL() + ". Please check network connectivity.", throwable))
                .onErrorMap(JAXBException.class, throwable -> new RuntimeException("Failed to get tour availability", throwable));

        com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail.SoapEnvelope soapEnvelope = soapEnvelopeMono.block();

        if (soapEnvelope != null) {
            if (soapEnvelope.getBody() != null) {
                if (soapEnvelope.getBody().getTransferAvailResponse() != null) {
                    if (soapEnvelope.getBody().getTransferAvailResponse().getTransferAvailRS() != null) {
                        return buildSoap(soapEnvelope.getBody().getTransferAvailResponse().getTransferAvailRS());
                    }
                }
            }
        }

        return null;
    }

    @Override
    public DailyTourDetailsRS searchDailyTourDetail(DefaultRecord.DetailRequest detailRequest) throws Exception {
        throw new ChameleonException(HttpStatus.NO_CONTENT, "Process not implemented");
    }

    private TransferAvailRS buildSoap(TransferAvailRS transferAvailRS) {
        TransferAvailRS transferAvailResponse = null;
        ExecutorService executor = Executors.newFixedThreadPool(10);

        if (transferAvailRS.getTransfer() != null &&
                transferAvailRS.getTransferItemAvail() != null &&
                !transferAvailRS.getTransferItemAvail().isEmpty()) {
            transferAvailResponse = transferAvailRS;
            List<Callable<Void>> tasks = new ArrayList<>();
            AtomicReference<Collection<Future<Void>>> futures = new AtomicReference<>();

            transferAvailResponse.getTransferItemAvail().forEach(transfer -> {
                if (transfer.getRates() != null && transfer.getRates().getRate() != null &&
                        !transfer.getRates().getRate().isEmpty()) {
                    transfer.getRates().getRate().forEach(rate -> {
                        tasks.add(new CalculatePriceTransfer(this.companyCom, this.companyuserCou, rate));
                    });

                    if (tasks.size() == 10) {
                        LibraryCommons.processBatch(executor, tasks);
                    }
                }
            });

            if (!tasks.isEmpty()) {
                LibraryCommons.processBatch(executor, tasks);
            }
        }
        executor.shutdown();

        return transferAvailResponse;
    }

    class CalculatePriceTransfer implements Runnable, Callable<Void> {
        private CompanyCom companyCom;
        private CompanyuserCou companyuserCou;
        private Rate rate;
        private DefaultRecord.MoneyWithRate moneyWithRate;

        public CalculatePriceTransfer(CompanyCom companyCom, CompanyuserCou companyuserCou, Rate rate) {
            this.companyCom = companyCom;
            this.rate = rate;
        }

        @Override
        public void run() {
            moneyWithRate = calculateFinalPrice(companyCom, companyuserCou, rate);
            rate.setPrice(null);
            rate.setMoney(moneyWithRate);
        }

        @Override
        public Void call() throws Exception {
            run();
            return null;
        }
    }


    private DefaultRecord.MoneyWithRate calculateFinalPrice(CompanyCom companyCom, CompanyuserCou companyuserCou,
                                                            Rate rate) {
        CompanyCom companyToProcessCalculation = new CompanyCom(new CompanyComId(companyCom.getId().getComId(),
                companyCom.getId().getComSequence()));
        if (companyuserCou != null) {
            companyToProcessCalculation = companyuserCou.getCompanyCom();
            calculatePrice.setUserId(companyuserCou.getId().getCouId());
        }

        calculatePrice.setProductType(Constants.PRODUCT_TYPE.TRANSFER);
        calculatePrice.setCompanyId(companyToProcessCalculation.getId().getComId());

        //The total price must be the price inside pricing_option.agent_cash - airline_taxes
        calculatePrice.setNet(new Money(
                rate.getPrice(),
                rate.getPrice().getCurrency(),
                rate.getPrice().getAmount().doubleValue()));
        calculatePrice.calculate();

        rate.setPrice(null);
        return new DefaultRecord.MoneyWithRate(
                calculatePrice.getCalculatedPrice().getId(),
                calculatePrice.getCalculatedPrice().getSales().getCurrency(),
                null,
                calculatePrice.getCalculatedPrice().getSales().getAmount()
        );
    }

    @Override
    public DailyTourAvailAsyncWithPaginationResponse searchDailyTour(DefaultRecord.ProductRequest productRequest) {
        throw new ChameleonException(HttpStatus.NO_CONTENT, "Process not implemented");
    }

    @Override
    public SearchAvailRS searchHotel(DefaultRecord.ProductRequest productRequest, EventEve eventEve, GlobalparametersGlp radius) {
        throw new ChameleonException(HttpStatus.NO_CONTENT, "Process not implemented");
    }

    @Override
    public CancellationPolicyRS searchHotelCancellationPolicy(DefaultRecord.HotelDetailRequest hotelDetailRequest) throws Exception {
        throw new ChameleonException(HttpStatus.NO_CONTENT, "Process not implemented");
    }

}
