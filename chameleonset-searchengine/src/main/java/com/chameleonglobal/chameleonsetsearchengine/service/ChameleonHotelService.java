package com.chameleonglobal.chameleonsetsearchengine.service;

import com.chameleonglobal.chameleonsetsearchengine.domain.LibraryCommons;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.Constants;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy.CancellationPolicyRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.*;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailyTourDetail.DailyTourDetailsRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.*;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.DailyTourAvailAsyncWithPaginationResponse;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.transferAvail.TransferAvailRS;
import com.chameleonglobal.chameleonsetsearchengine.domain.model.*;
import com.chameleonglobal.chameleonsetsearchengine.domain.redis.Money;
import com.chameleonglobal.chameleonsetsearchengine.exception.ChameleonException;
import com.chameleonglobal.chameleonsetsearchengine.repository.*;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.io.StringReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

@Service
@Slf4j
public class ChameleonHotelService extends MainChameleonService {
    private final CalculatePrice calculatePrice;
    private final GlobalParametersGlpRepository globalParametersGlpRepository;


    public ChameleonHotelService(CompanyintegratorCinRepository companyintegratorCinRepository,
                                 WebClient.Builder webClientBuilder, SuppliercitySciRepository suppliercitySciRepository,
                                 CompanyComRepository companyComRepository, CompanyuserCouRepository companyuserCouRepository,
                                 CalculatePrice calculatePrice, GlobalParametersGlpRepository globalParametersGlpRepository) {
        super(companyintegratorCinRepository, webClientBuilder, suppliercitySciRepository, companyComRepository, companyuserCouRepository);
        this.calculatePrice = calculatePrice;
        this.globalParametersGlpRepository = globalParametersGlpRepository;
    }

    private String buildHotelAvailAsyncResponseRequest(DefaultRecord.ProductRequest productRequest, EventEve eventEve, GlobalparametersGlp radius) {
        StringBuilder availableRoom = new StringBuilder();
        if (productRequest.passengers() != null && productRequest.passengers().adults() > 0) {

            availableRoom.append(String.format("""
                    <AvailableRoom>
                      %s
                    </AvailableRoom>
                    """, buildRoom(productRequest.passengers())));
        }

        return String.format("""
                        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                                         xmlns:web="http://webservice.chameleonws.com/">
                            <soapenv:Header/>
                            <soapenv:Body>
                                <web:HotelAvailAsync>
                                    <searchAvailRQ>
                                        <Login User="%s" Password="%s" PasswordEncrypted="true" CmsUser="true"/>
                                        <Currency>%s</Currency>
                                        <Language code="%s"/>
                                        <FilterOption>
                                           <Rating></Rating>
                                           <Language code="%s"/>
                                           <ReturnOnlyFirstRoom>false</ReturnOnlyFirstRoom>
                                           <ReturnOnlyFirstPicture>false</ReturnOnlyFirstPicture>
                                           <MergeHotel>true</MergeHotel>
                                           <DisneyCalendar>false</DisneyCalendar>
                                           <NewPackageSummary>false</NewPackageSummary>
                                           <SearchWithoutIntegrations>false</SearchWithoutIntegrations>
                                           <GeoLocationFilter>
                                             <Latitude>%s</Latitude>
                                             <Longitude>%s</Longitude>
                                             <Radius>%s</Radius>
                                           </GeoLocationFilter>
                                       </FilterOption>
                                        <IsRecursiveProcess>false</IsRecursiveProcess>
                                        <Enable>false</Enable>
                                        <AvailableRooms>
                                            %s
                                        </AvailableRooms>
                                        <Destinations>
                                        <Destination ArrivalCity="%s">
                                            <CheckIn>%sT00:00:00-03:00</CheckIn>
                                            <CheckOut>%sT00:00:00-03:00</CheckOut>
                                            <CountryCode>US</CountryCode>
                                        </Destination>
                                        </Destinations>
                                    </searchAvailRQ>
                                </web:HotelAvailAsync>
                            </soapenv:Body>
                        </soapenv:Envelope>
                        """,
                this.chameleonConnectionParameters.username(),
                this.chameleonConnectionParameters.password(),
                this.companyintegratorCin.getCompanyCom().getComSalesCurrency(),
                productRequest.language().code,
                productRequest.language().code,
                eventEve.getEveVenue().getVenLatitude(),
                eventEve.getEveVenue().getVenLongitude(),
                radius.getGlpValue(),
                availableRoom,
                this.suppliercitySci.getId().getSciSuppliercity(),
                productRequest.checkIn(),
                productRequest.checkOut()
        ).trim();
    }

    private String buildRoom(DefaultRecord.Guest guest) {
        StringBuilder roomBuilder = new StringBuilder();

        roomBuilder.append(
                String.format("""
                                <Room Id="1" Packaging="false">
                                <Guests>
                                %s
                                </Guests>
                                 </Room>
                                """,
                        buildGuestsHotel(guest))
        );

        return roomBuilder.toString();
    }

    private String buildGuestsHotel(DefaultRecord.Guest guest) {
        StringBuilder guestBuilder = new StringBuilder();
        if (guest.adults() > 0) {
            for (int i = 0; i < guest.adults(); i++) {
                guestBuilder.append(String.format("""
                            <Guest Id="%d" PaxType="AD">
                               <Age>30</Age>
                               <Title>Mr</Title>
                               <Email></Email>
                               <Phone></Phone>
                               <BirthDateDay>0</BirthDateDay>
                               <BirthDateMonth>0</BirthDateMonth>
                               <BirthDateYear>0</BirthDateYear>
                               <Nationality>US</Nationality>
                            </Guest>
                        """, i));
            }
        }

        if (guest.children() > 0) {
            for (int i = 0; i < guest.children(); i++) {
                guestBuilder.append(String.format("""
                            <Guest Id="%d" PaxType="CH">
                               <Age>30</Age>
                               <Title>Mr</Title>
                               <Email></Email>
                               <Phone></Phone>
                               <BirthDateDay>0</BirthDateDay>
                               <BirthDateMonth>0</BirthDateMonth>
                               <BirthDateYear>0</BirthDateYear>
                               <Nationality>US</Nationality>
                            </Guest>
                        """, i));
            }
        }
        return guestBuilder.toString();

    }

    @Override
    public SearchAvailRS searchHotel(DefaultRecord.ProductRequest productRequest, EventEve eventEve, GlobalparametersGlp radius) throws Exception {
        loadAllConfig(eventEve.getEveVenue().getVenCity().getId().toString());
        SearchAvailRS searchAvailRS = null;

        if (!StringUtils.hasText(productRequest.token())) {
            Mono<com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                    .uri("/AvailTransactions")
                    .contentType(MediaType.TEXT_XML)
                    .bodyValue(buildHotelAvailAsyncResponseRequest(productRequest, eventEve, radius))
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,
                            response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                    .onStatus(HttpStatusCode::is5xxServerError,
                            response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                    .bodyToMono(String.class)
                    .map(xmlString -> {
                        try {
                            // Use JAXB or other XML parser to convert the XML string to your object
                            JAXBContext jaxbContext = JAXBContext.newInstance(com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope.class);
                            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                            StringReader reader = new StringReader(xmlString);
                            return (com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope) unmarshaller.unmarshal(reader);
                        } catch (JAXBException e) {
                            throw new RuntimeException("Failed to parse XML response", e);
                        }
                    })
                    .onErrorMap(throwable -> new RuntimeException("Failed to get tour availability", throwable));

            com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope soapEnvelope = soapEnvelopeMono.block();

            try {
                if (soapEnvelope != null) {
                    if (soapEnvelope.getBody() != null) {
                        if (soapEnvelope.getBody().getHotelAvailAsyncResponse() != null) {
                            if (soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS() != null) {
                                if (soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().getSearchToken() != null
                                        && soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().getSearchToken().getSearchStatus() != null) {
                                    searchAvailRS = soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS();
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            Mono<com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                    .uri("/AvailTransactions")
                    .contentType(MediaType.TEXT_XML)
                    .bodyValue(hotelAvailAsyncResponseWithTokenRequest(productRequest.token(), productRequest, eventEve.getEveVenue(), radius))
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,
                            response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                    .onStatus(HttpStatusCode::is5xxServerError,
                            response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                    .bodyToMono(String.class)
                    .map(xmlString -> {
                        try {
                            // Use JAXB or other XML parser to convert the XML string to your object
                            JAXBContext jaxbContext = JAXBContext.newInstance(com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope.class);
                            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                            StringReader reader = new StringReader(xmlString);
                            return (com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope) unmarshaller.unmarshal(reader);
                        } catch (JAXBException e) {
                            throw new RuntimeException("Failed to parse XML response", e);
                        }
                    })
                    .onErrorMap(throwable -> new RuntimeException("Failed to get tour availability", throwable));

            com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope soapEnvelope = soapEnvelopeMono.block();
            if (soapEnvelope != null) {
                if (soapEnvelope.getBody() != null) {
                    if (soapEnvelope.getBody().getHotelAvailAsyncResponse() != null) {
                        if (soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS() != null) {
                            searchAvailRS = buildSoapHotel(soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS());
                        }
                    }
                }
            }
        }

        return searchAvailRS;
    }


    private String hotelAvailAsyncResponseWithTokenRequest(String token, DefaultRecord.ProductRequest productRequest, VenueVen venueVen, GlobalparametersGlp radius) throws Exception {

        return String.format("""
                        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:web="http://webservice.chameleonws.com/">
                            <soapenv:Header/>
                            <soapenv:Body>
                                <web:HotelAvailAsync>
                                    <searchAvailRQ>
                        				<Login User="%s" Password="%s" PasswordEncrypted="true" CmsUser="true"/>
                                        <searchToken>
                                            <token>%s</token>
                                        </searchToken>
                                        <FilterOption>
                                           <Rating></Rating>
                                           <ReturnOnlyFirstRoom>false</ReturnOnlyFirstRoom>
                                           <ReturnOnlyFirstPicture>false</ReturnOnlyFirstPicture>
                                           <MergeHotel>true</MergeHotel>
                                           <DisneyCalendar>false</DisneyCalendar>
                                           <NewPackageSummary>false</NewPackageSummary>
                                           <SearchWithoutIntegrations>false</SearchWithoutIntegrations>
                                           <GeoLocationFilter>
                                             <Latitude>%s</Latitude>
                                             <Longitude>%s</Longitude>
                                             <Radius>%s</Radius>
                                           </GeoLocationFilter>
                                       </FilterOption>
                                        <Destinations>
                                        <Destination ArrivalCity="%s">
                                            <CheckIn>%sT00:00:00-03:00</CheckIn>
                                            <CheckOut>%sT00:00:00-03:00</CheckOut>
                                            <CountryCode>US</CountryCode>
                                        </Destination>
                                        </Destinations>
                                    </searchAvailRQ>
                                </web:HotelAvailAsync>
                            </soapenv:Body>
                        </soapenv:Envelope>
                        """,
                this.chameleonConnectionParameters.username(),
                this.chameleonConnectionParameters.password(),
                token,
                venueVen.getVenLatitude(),
                venueVen.getVenLongitude(),
                radius.getGlpValue(),
                this.suppliercitySci.getId().getSciSuppliercity(),
                productRequest.checkIn(),
                productRequest.checkOut());
    }

    private SearchAvailRS callAsyncPaginatorProcess(String token, DefaultRecord.ProductRequest productRequest, VenueVen venueVen, GlobalparametersGlp radius) throws Exception {
        String status = "ONGOING";
        com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope soapEnvelope;
        do {
            //Sleep 3s
            try {
                Thread.sleep(3000); // Wait 1 second before checking again
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Polling interrupted: " + e.getMessage());
                return null;
            }

            Mono<com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                    .uri("/AvailTransactions")
                    .contentType(MediaType.TEXT_XML)
                    .bodyValue(hotelAvailAsyncResponseWithTokenRequest(token, productRequest, venueVen, radius))
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,
                            response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                    .onStatus(HttpStatusCode::is5xxServerError,
                            response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                    .bodyToMono(String.class)
                    .map(xmlString -> {
                        try {
                            // Use JAXB or other XML parser to convert the XML string to your object
                            JAXBContext jaxbContext = JAXBContext.newInstance(com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope.class);
                            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                            StringReader reader = new StringReader(xmlString);
                            return (com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope) unmarshaller.unmarshal(reader);
                        } catch (JAXBException e) {
                            throw new RuntimeException("Failed to parse XML response", e);
                        }
                    })
                    .onErrorMap(throwable -> new RuntimeException("Failed to get tour availability", throwable));

            soapEnvelope = soapEnvelopeMono.block();
            if (soapEnvelope != null) {
                if (soapEnvelope.getBody() != null) {
                    if (soapEnvelope.getBody().getHotelAvailAsyncResponse() != null) {
                        if (soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS() != null) {
                            if (soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().getSearchToken() != null) {
                                status = soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().getSearchToken().getSearchStatus();
                            }
                        }
                    }
                }
            }
        } while (status.equals("ONGOING"));

        //Now we will check the result of
        if (soapEnvelope != null) {
            if (soapEnvelope.getBody() != null) {
                if (soapEnvelope.getBody().getHotelAvailAsyncResponse() != null) {
                    return buildSoap(soapEnvelope);
                }
            }
        }

        return null;
    }

    @Override
    public DailyTourAvailAsyncWithPaginationResponse searchDailyTour(DefaultRecord.ProductRequest productRequest) throws
            Exception {
        throw new ChameleonException(HttpStatus.NO_CONTENT, "Process not implemented");
    }

    @Override
    public TransferAvailRS searchTransfer(DefaultRecord.TransferRequest transferRequest) throws Exception {
        throw new ChameleonException(HttpStatus.NO_CONTENT, "Process not implemented");
    }

    @Override
    public DailyTourDetailsRS searchDailyTourDetail(DefaultRecord.DetailRequest detailRequest) throws Exception {
        throw new ChameleonException(HttpStatus.NO_CONTENT, "Process not implemented");
    }

    private SearchAvailRS buildSoapHotel(SearchAvailRS searchAvailRS1) {
        SearchAvailRS searchAvailRS = null;

        if (searchAvailRS1 != null) {
            if (searchAvailRS1.getHotels() != null) {
                //Filter the Hotel's by start
                short starHotel = Short.parseShort(globalParametersGlpRepository.findById("STAR_HOTEL").orElse(null).getGlpValue());
                List<Hotel> hotels = searchAvailRS1.getHotels().getHotel().stream().filter(hotel -> hotel.getHotelCategory().getStar() >= starHotel).toList();

                searchAvailRS = new SearchAvailRS();
                searchAvailRS.setHotels(new Hotels());
                searchAvailRS.setSearchToken(searchAvailRS1.getSearchToken());
                if (hotels.size() > 50) {
                    searchAvailRS.getHotels().getHotel().addAll(hotels.subList(0, 49));
                } else {
                    searchAvailRS.getHotels().getHotel().addAll(hotels);
                }

                if (!CollectionUtils.isEmpty(searchAvailRS.getHotels().getHotel())) {
                    ExecutorService executor = Executors.newFixedThreadPool(10);
                    List<Callable<Void>> tasks = new ArrayList<>();

                    hotels.forEach(hotel -> {
                        if (hotel.getAvailableRooms() != null && hotel.getAvailableRooms().getAvailableRoom() != null && !hotel.getAvailableRooms().getAvailableRoom().isEmpty()) {
                            List<AvailableRoom> availableRooms = null;

                            if (hotel.getAvailableRooms().getAvailableRoom().size() >= 3) {
                                availableRooms = new ArrayList<>(hotel.getAvailableRooms().getAvailableRoom().subList(0, Math.min(2, hotel.getAvailableRooms().getAvailableRoom().size())));
                                hotel.getAvailableRooms().getAvailableRoom().clear();
                                hotel.getAvailableRooms().getAvailableRoom().addAll(availableRooms);
                            }

                            hotel.getAvailableRooms().getAvailableRoom().forEach(availableRoom -> {
                                if (availableRoom.getRoom() != null && !availableRoom.getRoom().isEmpty()) {
                                    availableRoom.getRoom().forEach(room -> {
                                        tasks.add(new CalculatePriceThread(this.companyCom, this.companyuserCou, room));

                                        if (tasks.size() == 10) {
                                            LibraryCommons.processBatch(executor, tasks);
                                        }
                                    });
                                }
                            });

                            if (!tasks.isEmpty())
                                LibraryCommons.processBatch(executor, tasks);
                        }
                    });

                    executor.shutdown();
                }
            }
        }

        return searchAvailRS;
    }

    private SearchAvailRS buildSoap(SoapEnvelope soapEnvelope) {
        SearchAvailRS searchAvailRS = null;
        com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope soap = new com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelAvailAsync.SoapEnvelope();
        soap.setBody(new SoapBody());
        soap.getBody().setHotelAvailAsyncResponse(new HotelAvailAsyncResponse());
        soap.getBody().getHotelAvailAsyncResponse().setSearchAvailRS(new SearchAvailRS());
        soap.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().setHotels(new Hotels());
        soap.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().getHotels().setHotel(new ArrayList<>());
        if (soapEnvelope.getBody() != null &&
                soapEnvelope.getBody().getHotelAvailAsyncResponse() != null &&
                soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().getHotels() != null &&
                !CollectionUtils.isEmpty(soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().getHotels().getHotel())) {

            if (soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().getHotels().getHotel().size() > 80) {
                soap.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().getHotels().getHotel().addAll(soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS().getHotels().getHotel().subList(0, 79));
                searchAvailRS = soap.getBody().getHotelAvailAsyncResponse().getSearchAvailRS();
            } else {
                searchAvailRS = soapEnvelope.getBody().getHotelAvailAsyncResponse().getSearchAvailRS();
            }

            if (!CollectionUtils.isEmpty(searchAvailRS.getHotels().getHotel())) {
                short starHotel = Short.parseShort(globalParametersGlpRepository.findById("STAR_HOTEL").orElse(null).getGlpValue());
                ExecutorService executor = Executors.newFixedThreadPool(10);
                List<Callable<Void>> tasks = new ArrayList<>();
                AtomicReference<Collection<Future<Void>>> futures = new AtomicReference<>();
                List<Hotel> hotels = searchAvailRS.getHotels().getHotel().stream().filter(hotel -> hotel.getHotelCategory().getStar() >= starHotel).toList();
                hotels.forEach(hotel -> {
                    if (hotel.getAvailableRooms() != null && hotel.getAvailableRooms().getAvailableRoom() != null && !hotel.getAvailableRooms().getAvailableRoom().isEmpty()) {
                        List<AvailableRoom> availableRooms = null;
                        if (hotel.getAvailableRooms().getAvailableRoom().size() >= 3) {
                            availableRooms = new ArrayList<>(hotel.getAvailableRooms().getAvailableRoom().subList(0, Math.min(2, hotel.getAvailableRooms().getAvailableRoom().size())));
                            hotel.getAvailableRooms().getAvailableRoom().clear();
                            hotel.getAvailableRooms().getAvailableRoom().addAll(availableRooms);
                        }
                        hotel.getAvailableRooms().getAvailableRoom().forEach(availableRoom -> {
                            if (availableRoom.getRoom() != null && !availableRoom.getRoom().isEmpty()) {
                                availableRoom.getRoom().forEach(room -> {
                                    tasks.add(new CalculatePriceThread(this.companyCom, this.companyuserCou, room));

                                    if (tasks.size() == 10) {
                                        LibraryCommons.processBatch(executor, tasks);
                                    }
                                });
                            }
                        });

                        if (!tasks.isEmpty()) {
                            LibraryCommons.processBatch(executor, tasks);
                        }

                    }
                });
                executor.shutdown();
                searchAvailRS.getHotels().getHotel().clear();
                searchAvailRS.getHotels().getHotel().addAll(hotels);

            }

        }
        return searchAvailRS;
    }

    private DefaultRecord.MoneyWithRate calculateFinalPrice(CompanyCom companyCom, CompanyuserCou companyuserCou,
                                                            Room room) {
        CompanyCom companyToProcessCalculation = new CompanyCom(new CompanyComId(companyCom.getId().getComId(),
                companyCom.getId().getComSequence()));
        if (companyuserCou != null) {
            companyToProcessCalculation = companyuserCou.getCompanyCom();
            calculatePrice.setUserId(companyuserCou.getId().getCouId());
        }

        calculatePrice.setProductType(Constants.PRODUCT_TYPE.HOTEL);
        calculatePrice.setCompanyId(companyToProcessCalculation.getId().getComId());

        //The total price must be the price inside pricing_option.agent_cash - airline_taxes
        Price priceRoom = room.getPrice();
        Price price = new Price(priceRoom.getPriceType(), priceRoom.getCurrency(), priceRoom.getBinding(), priceRoom.getCommission(), priceRoom.getExtraHourInclused(), priceRoom.getPricePerADT(), priceRoom.getPricePerADTOriginal(), priceRoom.getPricePerCHD(), priceRoom.getPricePerCHDOriginal(), priceRoom.getPricePerINF(), priceRoom.getPricePerINFOriginal(), priceRoom.getTotalADT(), priceRoom.getTotalCHD(), priceRoom.getTotalINF(), priceRoom.getChdConvertToADT(), priceRoom.getNett(), priceRoom.getCurrencyNett(), priceRoom.getRatePrice(), priceRoom.getDailyRate(), priceRoom.getTaxes(), priceRoom.getTaxADT(), priceRoom.getTaxCHD(), priceRoom.getTaxINF(), priceRoom.getCreditConvert(), priceRoom.getCurrencyNettOriginal(), priceRoom.getPriceValueOriginal(), priceRoom.getRatePriceOriginal(), priceRoom.getDailyRateOriginal(), priceRoom.getBoosterOrSeatType(), priceRoom.getTransferType(), priceRoom.getExtras(), priceRoom.getAditionalCost(), priceRoom.getAmount(), priceRoom.isFreeNight(), priceRoom.getDiscount(), priceRoom.getExtraNightPrice());
        calculatePrice.setNet(new Money(price,
                room.getPrice().getCurrency(),
                room.getPrice().getAmount().doubleValue()));
        calculatePrice.calculate();

        return new DefaultRecord.MoneyWithRate(
                calculatePrice.getCalculatedPrice().getId(),
                calculatePrice.getCalculatedPrice().getSales().getCurrency(),
                null,
                calculatePrice.getCalculatedPrice().getSales().getAmount()
        );
    }

    class CalculatePriceThread implements Runnable, Callable<Void> {
        private CompanyCom companyCom;
        private CompanyuserCou companyuserCou;
        private Room room;
        private DefaultRecord.MoneyWithRate moneyWithRate;

        public CalculatePriceThread(CompanyCom companyCom, CompanyuserCou companyuserCou, Room room) {
            this.companyCom = companyCom;
            this.room = room;
        }

        @Override
        public void run() {
            moneyWithRate = calculateFinalPrice(companyCom, companyuserCou, room);
            room.setMoney(moneyWithRate);
        }

        @Override
        public Void call() throws Exception {
            run();
            return null;
        }
    }

    @Override
    public CancellationPolicyRS searchHotelCancellationPolicy(DefaultRecord.HotelDetailRequest hotelDetailRequest) throws Exception {
        loadAllConfig(null);
        CancellationPolicyRS cancellationPolicyRS = null;

        Mono<com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy.SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                .uri("/CancellationPolicyTransactions")
                .contentType(MediaType.TEXT_XML)
                .bodyValue(buildHotelCancellationPolicyResponseRequest(hotelDetailRequest))
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                .bodyToMono(String.class)
                .map(xmlString -> {
                    try {// Use JAXB or other XML parser to convert the XML string to your object
                        JAXBContext jaxbContext = JAXBContext.newInstance(com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy.SoapEnvelope.class);
                        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                        StringReader reader = new StringReader(xmlString);
                        return (com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy.SoapEnvelope) unmarshaller.unmarshal(reader);
                    } catch (JAXBException e) {
                        throw new RuntimeException("Failed to parse XML response", e);
                    }
                })
                .onErrorMap(throwable -> new RuntimeException("Failed to get tour availability", throwable));

        com.chameleonglobal.chameleonsetsearchengine.domain.dto.hotelCancellationPolicy.SoapEnvelope soapEnvelope = soapEnvelopeMono.block();

        try {
            if (soapEnvelope != null) {
                if (soapEnvelope.getBody() != null) {
                    if (soapEnvelope.getBody().getHotelCancellationPolicyResponse() != null) {
                        if (soapEnvelope.getBody().getHotelCancellationPolicyResponse().getCancellationPolicyRS() != null) {
                            cancellationPolicyRS = soapEnvelope.getBody().getHotelCancellationPolicyResponse().getCancellationPolicyRS();
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return cancellationPolicyRS;
    }

    private String buildHotelCancellationPolicyResponseRequest(DefaultRecord.HotelDetailRequest hotelDetailRequest) {
        Hotel hotel = hotelDetailRequest.hotels().getFirst();
        AvailableRoom ar = hotel.getAvailableRooms().getAvailableRoom().getFirst();
        Room room = hotel.getAvailableRooms().getAvailableRoom().getFirst().getRoom().getFirst();

        StringBuilder guests = new StringBuilder();
        ar.getRoom().getFirst().getGuests().getGuest().forEach(guest -> {
            guests.append(
                    String.format("""
                                     <Guest Id="%s" PaxType="%s">
                                         <Age>%s</Age>
                                         <Title>%s</Title>
                                         <BirthDateDay>0</BirthDateDay>
                                         <BirthDateMonth>0</BirthDateMonth>
                                         <BirthDateYear>0</BirthDateYear>
                                     </Guest>
                                    """,
                            guest.getId(),
                            guest.getPaxType(),
                            guest.getAge(),
                            guest.getTitle()
                            ).trim()
            );
        });

        Constants.INTEGRATION_SUPPLIER integrationSupplier = Arrays.stream(Constants.INTEGRATION_SUPPLIER.values())
                .filter(e -> e.hubID2.equals(ar.getSubSupplier()))
                .findFirst()
                .orElse(null);

        if (integrationSupplier != null) {
            return String.format("""
                            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:web="http://webservice.chameleonws.com/">
                                <soapenv:Header/>
                                <soapenv:Body>
                                    <web:HotelCancellationPolicy>
                                        <cancellationPolicyRQ>
                                            <SupplierID>%s</SupplierID>
                                            <Login User="%s" Password="%s" PasswordEncrypted="true" CmsUser="true"/>
                                            <Currency>%s</Currency>
                                            <IsRecursiveProcess>false</IsRecursiveProcess>
                                            <Enable>false</Enable>
                                            <DontSendEmail>false</DontSendEmail>
                                            <Hotel Supplier="%s" SubSupplier="%s" Code="%s" APIIntegration="false">
                                                <Address>
                                                    <City Code="%s">
                                                        <Country Code="%s">
                                                            <Name>%s</Name>
                                                        </Country>
                                                        <Name>%s</Name>
                                                    </City>
                                                    <Address>%s</Address>
                                                    <PostalCode>%s</PostalCode>
                                                    <Latitude>%s</Latitude>
                                                    <Longitude>%s</Longitude>
                                                </Address>
                                                <ChameleonSelect>false</ChameleonSelect>
                                                <ChmlnType>0</ChmlnType>
                                                <DestinationID>%s</DestinationID>
                                                <Description/>
                                                <DateFrom>%s</DateFrom>
                                                <DateTo>%s</DateTo>
                                                <MaxAgeINF>0</MaxAgeINF>
                                                <MaxAgeCHD>0</MaxAgeCHD>
                                                <AvailableRooms>
                                                    <AvailableRoom TotalAvailRoom="%s" Supplier="%s" SubSupplier="%s" Network="%s" Code="%s" DepositRule="N" DepositValue="0">
                                                        <Room Id="1" Refundable="false" Packaging="false" Token="%s" roomCandidateRefId="%s">
                                                            <Guests>
                                                                %s
                                                            </Guests>
                                                            <Board Code="%s" ShortDescription="%s"></Board>
                                                            <RoomType Characteristic="" Code="%s">%s</RoomType>
                                                            <Availability Code="%s">%s</Availability>
                                                            <Price Currency="%s" Binding="" Commission="0" Nett="%s" CurrencyNett="%s" RatePrice="0" DailyRate="%s" CreditConvert="0" CurrencyNettOriginal="%s" PriceValueOriginal="%s" RatePriceOriginal="0" DailyRateOriginal="%s">
                                                                <amount>%s</amount>
                                                                <freeNight>false</freeNight>
                                                            </Price>
                                                            <TaxAndFees/>
                                                            <CancellationPolicies/>
                                                        </Room>
                                                        <Display>true</Display>
                                                        <Selected>false</Selected>
                                                    </AvailableRoom>
                                                </AvailableRooms>
                                            </Hotel>
                                        </cancellationPolicyRQ>
                                    </web:HotelCancellationPolicy>
                                </soapenv:Body>
                            </soapenv:Envelope>
                            """,
                    integrationSupplier.hubID,
                    this.chameleonConnectionParameters.username(),
                    this.chameleonConnectionParameters.password(),
                    this.companyintegratorCin.getCompanyCom().getComSalesCurrency(),
                    integrationSupplier.hubID,
                    integrationSupplier.hubID2,
                    ar.getCode(),
                    hotel.getAddress().getCity().getCode(),
                    hotel.getAddress().getCity().getCountry().getCode(),
                    hotel.getAddress().getCity().getCountry().getName(),
                    hotel.getAddress().getCity().getName(),
                    hotel.getAddress().getAddress(),
                    hotel.getAddress().getPostalCode(),
                    hotel.getAddress().getLatitude(),
                    hotel.getAddress().getLongitude(),
                    hotel.getDestinationID(),
                    new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX").format(hotel.getDateFrom()),
                    new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX").format(hotel.getDateTo()),
                    ar.getTotalAvailRoom(),
                    integrationSupplier.hubID,
                    integrationSupplier.hubID2,
                    ar.getNetwork(),
                    ar.getCode(),
                    room.getToken(),
                    room.getRoomCandidateRefId(),
                    guests,
                    room.getBoard().getCode(),
                    room.getBoard().getShortDescription(),
                    room.getRoomType().getCode(),
                    room.getRoomType().getDescription(),
                    room.getAvailability().getCode(),
                    room.getAvailability().getDescription(),
                    room.getPrice().getCurrency(),
                    room.getPrice().getNett(),
                    room.getPrice().getCurrencyNett(),
                    room.getPrice().getDailyRate(),
                    room.getPrice().getCurrencyNettOriginal(),
                    room.getPrice().getPriceValueOriginal(),
                    room.getPrice().getDailyRateOriginal(),
                    room.getPrice().getAmount()
            ).trim();
        } else {
            return "";
        }
    }
}
