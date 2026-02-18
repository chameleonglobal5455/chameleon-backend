package com.chameleonglobal.chameleonsetsearchengine.service;


import com.chameleonglobal.chameleonsetsearchengine.domain.LibraryCommons;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.Constants;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.Rate;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.DailyTourDetailsRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.DailyTourDetailsResponse;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.DailyTour;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.DailyTourAvailAsyncWithPaginationResponse;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.DailyToursAvailRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAvailAsync.SoapEnvelope;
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
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.io.StringReader;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

@Service
@Slf4j
public class ChameleonDailyTourService extends MainChameleonService {
    protected Marshaller marshaller;
    private final CalculatePrice calculatePrice;

    protected ChameleonDailyTourService(CompanyintegratorCinRepository companyintegratorCinRepository, WebClient.Builder webClientBuilder, SuppliercitySciRepository suppliercitySciRepository, CompanyComRepository companyComRepository, CompanyuserCouRepository companyuserCouRepository, CalculatePrice calculatePrice) {
        super(companyintegratorCinRepository, webClientBuilder, suppliercitySciRepository, companyComRepository, companyuserCouRepository);
        this.calculatePrice = calculatePrice;

        try {
            JAXBContext context = JAXBContext.newInstance(DailyTour.class);
            this.marshaller = context.createMarshaller();
            this.marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            this.marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }

    private String buildDailyTourAvailAsyncSoapRequest(DefaultRecord.ProductRequest productRequest) {
        StringBuilder paxListXml = new StringBuilder();
        if (productRequest.passengers().adults() > 0) {
            for (int paxADT = 1; paxADT <= productRequest.passengers().adults(); paxADT++) {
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

        if (productRequest.passengers().children() > 0) {
            for (int paxCHD = 1; paxCHD <= productRequest.passengers().children(); paxCHD++) {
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

        return String.format("""
                        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                                         xmlns:web="http://webservice.chameleonws.com/">
                            <soapenv:Header/>
                            <soapenv:Body>
                                <web:DailyTourAvailAsync>
                                    <DailyToursAvailRQ>
                                        <Login User="%s" Password="%s" PasswordEncrypted="true" CmsUser="true"/>
                                        <Currency>%s</Currency>
                                        <Language code="%s"/>
                                        <FilterOption>
                                            <Language code="%s"/>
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
                                        <System>%s</System>
                                        <Enable>false</Enable>
                                        <PaxList>
                                            %s
                                        </PaxList>
                                        <Destination ArrivalCity="%s">
                                            <CheckIn>%sT00:00:00-03:00</CheckIn>
                                            <CheckOut>%sT00:00:00-03:00</CheckOut>
                                        </Destination>
                                        <DateFrom>%sT00:00:00-03:00</DateFrom>
                                        <DateTo>%sT00:00:00-03:00</DateTo>
                                    </DailyToursAvailRQ>
                                </web:DailyTourAvailAsync>
                            </soapenv:Body>
                        </soapenv:Envelope>
                        """,
                this.chameleonConnectionParameters.username(),
                this.chameleonConnectionParameters.password(),
                this.companyintegratorCin.getCompanyCom().getComSalesCurrency(),
                productRequest.language().code,
                productRequest.language().code,
                "BUYERCONNECT",
                paxListXml,
                this.suppliercitySci.getId().getSciSuppliercity(),
                productRequest.checkIn(),
                productRequest.checkOut(),
                productRequest.checkIn(),
                productRequest.checkOut()
        ).trim();
    }

    @Override
    public DailyTourAvailAsyncWithPaginationResponse searchDailyTour(DefaultRecord.ProductRequest productRequest) throws Exception {
        loadAllConfig(productRequest.cityId().toString());
        DailyTourAvailAsyncWithPaginationResponse dTourResponse = null;

        if (!StringUtils.hasText(productRequest.token())) {
            Mono<SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                    .uri("/AvailTransactions")
                    .contentType(MediaType.TEXT_XML)
                    .bodyValue(buildDailyTourAvailAsyncSoapRequest(productRequest))
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,
                            response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                    .onStatus(HttpStatusCode::is5xxServerError,
                            response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                    .bodyToMono(String.class)
                    .map(xmlString -> {
                        try {
                            // Use JAXB or other XML parser to convert the XML string to your object
                            JAXBContext jaxbContext = JAXBContext.newInstance(SoapEnvelope.class);
                            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                            StringReader reader = new StringReader(xmlString);
                            return (SoapEnvelope) unmarshaller.unmarshal(reader);
                        } catch (JAXBException e) {
                            throw new RuntimeException("Failed to parse XML response", e);
                        }
                    })
                    .onErrorMap(UnknownHostException.class, throwable -> new RuntimeException("Cannot connect to " + this.chameleonConnectionParameters.URL() + ". Please check network connectivity.", throwable))
                    .onErrorMap(JAXBException.class, throwable -> new RuntimeException("Failed to get tour availability", throwable));

            SoapEnvelope soapEnvelope = soapEnvelopeMono.block();

            if (soapEnvelope != null && soapEnvelope.getBody() != null
                    && soapEnvelope.getBody().getSearchDestinationResponse() != null && soapEnvelope.getBody().getSearchDestinationResponse().getDailyToursAvailRS() != null) {
                dTourResponse = new DailyTourAvailAsyncWithPaginationResponse();
                dTourResponse.setDailyToursAvailRS(new DailyToursAvailRS());
                dTourResponse.getDailyToursAvailRS().setSearchToken(soapEnvelope.getBody().getSearchDestinationResponse().getDailyToursAvailRS().getSearchToken());
            }
        } else {
            Mono<com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                    .uri("/AvailTransactions")
                    .contentType(MediaType.TEXT_XML)
                    .bodyValue(buildDailyTourAvailAsyncWithPaginationRequest(productRequest.token()))
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,
                            response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                    .onStatus(HttpStatusCode::is5xxServerError,
                            response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                    .bodyToMono(String.class)
                    .map(xmlString -> {
                        try {
                            // Use JAXB or other XML parser to convert the XML string to your object
                            JAXBContext jaxbContext = JAXBContext.newInstance(com.chameleonglobal.chameleonsetsearchengine.
                                    domain.dto.dailytourAsyncPaginator.SoapEnvelope.class);
                            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                            StringReader reader = new StringReader(xmlString);
                            return (com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.SoapEnvelope) unmarshaller.unmarshal(reader);
                        } catch (JAXBException e) {
                            throw new RuntimeException("Failed to parse XML response", e);
                        }
                    })
                    .onErrorMap(throwable -> new RuntimeException("Failed to get tour availability", throwable));

            com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.SoapEnvelope soapEnvelope = soapEnvelopeMono.block();

            if (soapEnvelope != null && soapEnvelope.getBody() != null && soapEnvelope.getBody().getDailyTourAvailAsyncWithPaginationResponse() != null) {
                dTourResponse = buildSoap(soapEnvelope.getBody().getDailyTourAvailAsyncWithPaginationResponse());
            }
        }

        return dTourResponse;
    }

    private String buildDailyTourAvailAsyncWithPaginationRequest(String token) {
        return String.format("""
                        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:web="http://webservice.chameleonws.com/">
                            <soapenv:Header/>
                            <soapenv:Body>
                                <web:DailyTourAvailAsyncWithPagination>
                                    <DailyToursAvailRQ>
                        				<Login User="%s" Password="%s" PasswordEncrypted="true" CmsUser="true"/>
                                        <searchToken>
                                            <token>%s</token>
                                        </searchToken>
                                    </DailyToursAvailRQ>
                                </web:DailyTourAvailAsyncWithPagination>
                            </soapenv:Body>
                        </soapenv:Envelope>
                        """,
                this.chameleonConnectionParameters.username(),
                this.chameleonConnectionParameters.password(),
                token);
    }

    private DailyTourAvailAsyncWithPaginationResponse callAsyncPaginatorProcess(String token) {
        String status = "ONGOING";
        com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.SoapEnvelope soapEnvelope;
        do {
            //Sleep 3s
            try {
                Thread.sleep(3000); // Wait 1 second before checking again
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Polling interrupted: " + e.getMessage());
                return null;
            }

            Mono<com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                    .uri("/AvailTransactions")
                    .contentType(MediaType.TEXT_XML)
                    .bodyValue(buildDailyTourAvailAsyncWithPaginationRequest(token))
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,
                            response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                    .onStatus(HttpStatusCode::is5xxServerError,
                            response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                    .bodyToMono(String.class)
                    .map(xmlString -> {
                        try {
                            // Use JAXB or other XML parser to convert the XML string to your object
                            JAXBContext jaxbContext = JAXBContext.newInstance(com.chameleonglobal.chameleonsetsearchengine.
                                    domain.dto.dailytourAsyncPaginator.SoapEnvelope.class);
                            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                            StringReader reader = new StringReader(xmlString);
                            return (com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.SoapEnvelope) unmarshaller.unmarshal(reader);
                        } catch (JAXBException e) {
                            throw new RuntimeException("Failed to parse XML response", e);
                        }
                    })
                    .onErrorMap(throwable -> new RuntimeException("Failed to get tour availability", throwable));

            soapEnvelope = soapEnvelopeMono.block();
            if (soapEnvelope != null) {
                if (soapEnvelope.getBody() != null) {
                    if (soapEnvelope.getBody().getDailyTourAvailAsyncWithPaginationResponse() != null) {
                        if (soapEnvelope.getBody().getDailyTourAvailAsyncWithPaginationResponse().getDailyToursAvailRS() != null) {
                            if (soapEnvelope.getBody().getDailyTourAvailAsyncWithPaginationResponse().getDailyToursAvailRS().getSearchToken() != null &&
                                    soapEnvelope.getBody().getDailyTourAvailAsyncWithPaginationResponse().getDailyToursAvailRS().getSearchToken().getSearchStatus() != null) {
                                status = soapEnvelope.getBody().getDailyTourAvailAsyncWithPaginationResponse().getDailyToursAvailRS().getSearchToken().getSearchStatus();
                            }
                        }
                    }
                }
            }
        } while (status.equals("ONGOING"));

        //Now we will check the result of
        if (soapEnvelope != null) {
            if (soapEnvelope.getBody() != null) {
                if (soapEnvelope.getBody().getDailyTourAvailAsyncWithPaginationResponse() != null) {
                    return buildSoap(soapEnvelope.getBody().getDailyTourAvailAsyncWithPaginationResponse());
                }
            }
        }

        return null;
    }

    private DailyTourAvailAsyncWithPaginationResponse buildSoap(DailyTourAvailAsyncWithPaginationResponse dailyTourAvailAsyncWithPaginationResponse) {
        DailyTourAvailAsyncWithPaginationResponse tourAvailAsyncWithPaginationResponse = new DailyTourAvailAsyncWithPaginationResponse();
        DailyToursAvailRS dailyToursAvailRS = null;

        if (dailyTourAvailAsyncWithPaginationResponse.getDailyToursAvailRS() != null &&
                dailyTourAvailAsyncWithPaginationResponse.getDailyToursAvailRS().getDailyTour() != null &&
                !dailyTourAvailAsyncWithPaginationResponse.getDailyToursAvailRS().getDailyTour().isEmpty()) {

            if (dailyTourAvailAsyncWithPaginationResponse.getDailyToursAvailRS().getDailyTour().size() >= 80) {
                dailyTourAvailAsyncWithPaginationResponse.getDailyToursAvailRS().getDailyTour().subList(0, 79);
            }

            dailyToursAvailRS = dailyTourAvailAsyncWithPaginationResponse.getDailyToursAvailRS();

            ExecutorService executor = Executors.newFixedThreadPool(10);
            if (dailyToursAvailRS.getDailyTour() != null && !dailyToursAvailRS.getDailyTour().isEmpty()) {
                List<Callable<Void>> tasks = new ArrayList<>();
                AtomicReference<Collection<Future<Void>>> futures = new AtomicReference<>();
                dailyToursAvailRS.getDailyTour().forEach(dailyTour -> {
                    if (dailyTour.getRates() != null && dailyTour.getRates().getRateDate() != null &&
                            !dailyTour.getRates().getRateDate().isEmpty()) {
                        dailyTour.getRates().getRateDate().forEach(rateDate -> {
                            rateDate.getRate().forEach(rate -> {
                                tasks.add(new CalculatePriceThreadDailyTour(this.companyCom, this.companyuserCou, rate));

                                if (tasks.size() == 10) {
                                    LibraryCommons.processBatch(executor, tasks);
                                }
                            });
                        });

                        if (!tasks.isEmpty()) {
                            LibraryCommons.processBatch(executor, tasks);
                        }
                    }
                });
                executor.shutdown();
            }
        }

        tourAvailAsyncWithPaginationResponse.setDailyToursAvailRS(dailyToursAvailRS);

        return tourAvailAsyncWithPaginationResponse;
    }

    class CalculatePriceThreadDailyTour implements Runnable, Callable<Void> {
        private CompanyCom companyCom;
        private CompanyuserCou companyuserCou;
        private Rate rate;
        private DefaultRecord.MoneyWithRate moneyWithRate;

        public CalculatePriceThreadDailyTour(CompanyCom companyCom, CompanyuserCou companyuserCou, Rate rate) {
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

    class CalculatePriceThreadDailyTourDetails implements Runnable, Callable<Void> {
        private CompanyCom companyCom;
        private CompanyuserCou companyuserCou;
        private Rate rate;
        private DefaultRecord.MoneyWithRate moneyWithRate;

        public CalculatePriceThreadDailyTourDetails(CompanyCom companyCom, CompanyuserCou companyuserCou, Rate rate) {
            this.companyCom = companyCom;
            this.rate = rate;
        }

        @Override
        public void run() {
            moneyWithRate = calculateFinalPriceDetails(companyCom, companyuserCou, rate);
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

        calculatePrice.setProductType(Constants.PRODUCT_TYPE.TOUR);
        calculatePrice.setCompanyId(companyToProcessCalculation.getId().getComId());

        //The total price must be the price inside pricing_option.agent_cash - airline_taxes
        calculatePrice.setNet(new Money(rate.getPrice(),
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

    private DefaultRecord.MoneyWithRate calculateFinalPriceDetails(CompanyCom companyCom, CompanyuserCou companyuserCou,
                                                                   Rate rate) {
        CompanyCom companyToProcessCalculation = new CompanyCom(new CompanyComId(companyCom.getId().getComId(),
                companyCom.getId().getComSequence()));
        if (companyuserCou != null) {
            companyToProcessCalculation = companyuserCou.getCompanyCom();
            calculatePrice.setUserId(companyuserCou.getId().getCouId());
        }

        calculatePrice.setProductType(Constants.PRODUCT_TYPE.TOUR);
        calculatePrice.setCompanyId(companyToProcessCalculation.getId().getComId());

        //The total price must be the price inside pricing_option.agent_cash - airline_taxes
        calculatePrice.setNet(new Money(rate.getPrice(),
                rate.getPrice().getCurrency(),
                rate.getPrice().getAmount().doubleValue()));
        calculatePrice.calculate();

        return new DefaultRecord.MoneyWithRate(
                calculatePrice.getCalculatedPrice().getId(),
                calculatePrice.getCalculatedPrice().getSales().getCurrency(),
                null,
                calculatePrice.getCalculatedPrice().getSales().getAmount()
        );
    }

    @Override
    public SearchAvailRS searchHotel(DefaultRecord.ProductRequest productRequest, EventEve eventEve, GlobalparametersGlp radius) throws Exception {
        throw new ChameleonException(HttpStatus.NO_CONTENT, "Process not implemented");
    }

    @Override
    public TransferAvailRS searchTransfer(DefaultRecord.TransferRequest transferRequest) throws Exception {
        throw new ChameleonException(HttpStatus.NO_CONTENT, "Process not implemented");
    }

    @Override
    public DailyTourDetailsRS searchDailyTourDetail(DefaultRecord.DetailRequest detailRequest) throws Exception {
        loadAllConfig();

        if (detailRequest.dailyTours() != null && detailRequest.dailyTours().getFirst() != null && detailRequest.dailyTours().getFirst().getRates() != null
                && detailRequest.dailyTours().getFirst().getRates().getRateDate() != null && !detailRequest.dailyTours().getFirst().getRates().getRateDate().isEmpty()) {

            Mono<com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.SoapEnvelope> soapEnvelopeMono =
                    this.webClient.post()
                            .uri("/AvailTransactions")
                            .contentType(MediaType.TEXT_XML)
                            .bodyValue(buildDetailDailyTourRequest(detailRequest.dailyTours().getFirst()))
                            .retrieve()
                            .onStatus(HttpStatusCode::is4xxClientError,
                                    response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                            .onStatus(HttpStatusCode::is5xxServerError,
                                    response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                            .bodyToMono(String.class)
                            .map(xmlString -> {
                                try {
                                    // Use JAXB or other XML parser to convert the XML string to your object
                                    JAXBContext jaxbContext = JAXBContext.newInstance(com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.SoapEnvelope.class);
                                    Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                                    StringReader reader = new StringReader(xmlString);
                                    return (com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.SoapEnvelope) unmarshaller.unmarshal(reader);
                                } catch (JAXBException e) {
                                    throw new RuntimeException("Failed to parse XML response", e);
                                }
                            })
                            .onErrorMap(throwable -> new RuntimeException("Failed to get tour availability", throwable));

            com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.SoapEnvelope soapEnvelope = soapEnvelopeMono.block();
            DailyTourDetailsRS dTourDetailResponse = null;
            if (soapEnvelope != null) {
                if (soapEnvelope.getBody() != null) {
                    if (soapEnvelope.getBody().getDailyTourDetailsRS() != null) {
                        if (soapEnvelope.getBody().getDailyTourDetailsRS().getDailyToursAvailRS() != null) {
                            if (soapEnvelope.getBody().getDailyTourDetailsRS().getDailyToursAvailRS().getDailyTours() != null
                                    && soapEnvelope.getBody().getDailyTourDetailsRS().getDailyToursAvailRS().getDailyTours().getDailyTour() != null &&
                                    !soapEnvelope.getBody().getDailyTourDetailsRS().getDailyToursAvailRS().getDailyTours().getDailyTour().isEmpty()) {
                                dTourDetailResponse = buildDailyTourDetailRS(soapEnvelope.getBody().getDailyTourDetailsRS());
                            }
                        }
                    }
                }
            }

            return dTourDetailResponse;
        } else {
            throw new ChameleonException(HttpStatus.NOT_FOUND, "No details found for this DailyTour.");
        }
    }

    private String buildDetailDailyTourRequest(DailyTour dailyTour) {
        dailyTour.setGuests(dailyTour.getRates().getRateDate().getFirst().getRate().getFirst().getGuests());
        return String.format("""
                        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:web="http://webservice.chameleonws.com/" xmlns:ns="http://www.opentravel.org/OTA/2003/05">
                            <soapenv:Header/>
                            <soapenv:Body>
                                <web:DailyTourDetails>
                                    <DailyTourDetailsRQ BookingUUID="%s" xmlns:ns2="http://www.opentravel.org/OTA/2003/05">
                                        <RequestIP>0.0.0.1</RequestIP>
                                        <SupplierID>CTS</SupplierID>
                                        <Login User="%s" Password="%s" PasswordEncrypted="true" CmsUser="true"/>
                                        <Currency>%s</Currency>
                                        <Language code="en_US"/>
                                        <IsRecursiveProcess>false</IsRecursiveProcess>
                                        <Enable>false</Enable>
                                        <DontSendEmail>false</DontSendEmail>
                                        <StartDateFilter>%s</StartDateFilter>
                                        <EndDateFilter>%s</EndDateFilter>
                                        <DailyTours>
                                            %s
                                        </DailyTours>
                                        <RequestDate>%s</RequestDate>
                                        <SearchAllDispatch>false</SearchAllDispatch>
                                        <SearchResourceOnProducts>false</SearchResourceOnProducts>
                                        <Reference>%s</Reference>
                                    </DailyTourDetailsRQ>
                                </web:DailyTourDetails>
                            </soapenv:Body>
                        </soapenv:Envelope>
                        """,
                UUID.randomUUID(),
                this.chameleonConnectionParameters.username(),
                this.chameleonConnectionParameters.password(),
                this.companyintegratorCin.getCompanyCom().getComSalesCurrency(),
                dailyTour.getRates().getRateDate().getFirst().getRateDate(),
                dailyTour.getRates().getRateDate().getLast().getRateDate(),
                returnDailyTourItemXML(dailyTour),
                ZonedDateTime.now(ZoneOffset.ofHours(-3)).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME),
                dailyTour.getSpecialRequest());
    }

    private String returnDailyTourItemXML(DailyTour dailyTour) {
        try {
            StringWriter writer = new StringWriter();
            this.marshaller.marshal(dailyTour, writer);

            return writer.toString();
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }

    private DailyTourDetailsRS buildDailyTourDetailRS(DailyTourDetailsResponse dailyTourDetailsResponse) {
        DailyTourDetailsRS dailyTourDetailsRS = null;

        if (dailyTourDetailsResponse.getDailyToursAvailRS() != null &&
                dailyTourDetailsResponse.getDailyToursAvailRS().getDailyTours() != null &&
                dailyTourDetailsResponse.getDailyToursAvailRS().getDailyTours().getDailyTour() != null &&
                !dailyTourDetailsResponse.getDailyToursAvailRS().getDailyTours().getDailyTour().isEmpty()) {

            if (dailyTourDetailsResponse.getDailyToursAvailRS().getDailyTours().getDailyTour().size() >= 80) {
                dailyTourDetailsResponse.getDailyToursAvailRS().getDailyTours().getDailyTour().subList(0, 79);
            }
            dailyTourDetailsRS = dailyTourDetailsResponse.getDailyToursAvailRS();
            ExecutorService executor = Executors.newFixedThreadPool(10);
            if (dailyTourDetailsRS.getDailyTours() != null && dailyTourDetailsRS.getDailyTours().getDailyTour() != null
                    && !dailyTourDetailsRS.getDailyTours().getDailyTour().isEmpty()) {
                List<Callable<Void>> tasks = new ArrayList<>();
                AtomicReference<Collection<Future<Void>>> futures = new AtomicReference<>();
                dailyTourDetailsRS.getDailyTours().getDailyTour().forEach(dailyTour -> {
                    if (dailyTour.getRates() != null && dailyTour.getRates().getRateDate() != null &&
                            !dailyTour.getRates().getRateDate().isEmpty()) {
                        dailyTour.getRates().getRateDate().forEach(rateDate -> {
                            rateDate.getRate().forEach(rate -> {
                                tasks.add(new CalculatePriceThreadDailyTourDetails(this.companyCom, this.companyuserCou, rate));

                                if (tasks.size() == 10) {
                                    LibraryCommons.processBatch(executor, tasks);
                                }

                            });
                        });

                        if (!tasks.isEmpty()) {
                            LibraryCommons.processBatch(executor, tasks);
                        }
                    }
                });
                executor.shutdown();
            }
        }
        return dailyTourDetailsRS;
    }

    @Override
    public CancellationPolicyRS searchHotelCancellationPolicy(DefaultRecord.HotelDetailRequest hotelDetailRequest) throws Exception {
        throw new ChameleonException(HttpStatus.NO_CONTENT, "Process not implemented");
    }
}
