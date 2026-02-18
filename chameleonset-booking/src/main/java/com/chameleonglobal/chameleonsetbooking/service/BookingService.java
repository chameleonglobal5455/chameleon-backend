package com.chameleonglobal.chameleonsetbooking.service;

import com.chameleonglobal.chameleonsetbooking.domain.dto.Constants;
import com.chameleonglobal.chameleonsetbooking.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetbooking.domain.dto.LibraryCommons;
import com.chameleonglobal.chameleonsetbooking.domain.dto.LibraryConverterCommons;
import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.*;
import com.chameleonglobal.chameleonsetbooking.domain.model.*;
import com.chameleonglobal.chameleonsetbooking.domain.redis.CalculatedPrice;
import com.chameleonglobal.chameleonsetbooking.domain.redis.Event;
import com.chameleonglobal.chameleonsetbooking.exception.ChameleonException;
import com.chameleonglobal.chameleonsetbooking.repository.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

@Service
@Slf4j
public class BookingService {
    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    private String oauth2URL = "https://developer.chameleon.global:8481/realms/sandbox";
    @Value("${spring.key.client-id-internal-oauth}")
    private String clientIdInternalOauth = "api-sandbox";
    @Value("${spring.key.username-internal-oauth}")
    private String usernameInternalOauth = "chameleon-set-api";
    @Value("${spring.key.password-internal-oauth}")
    private String passwordInternalOauth = "Au5MSwKatUb4629mJxX3jF";
    @Value("${spring.key.payment-gateway}")
    private String paymentGatewayURL = "http://chameleonset-paymentgateway/payment-gateway/v1";
    @Value("${spring.key.financial}")
    private String financialURL = "http://chameleonset-financial/financial/v1";
    @Value("${spring.key.white-label}")
    private String whiteLabelURL = "http://chameleonset-wl/wl/v1";

    final WebClient webClientPayment;

    final CompanyuserCouRepository companyuserCouRepository;
    final EventRepository eventRepository;
    final LibraryConverterCommons libraryConverterCommons;
    final CalculatedPriceRepository calculatedPriceRepository;

    private CompanyuserCou companyuserCou;
    private BookingBok bookingBok;
    final BookingBokRepository bookingBokRepository;

    protected String token;

    final RestTemplate restTemplate;
    final OneClicketBookingService oneClicketBookingService;
    final VictoryLiveBookingService victoryLiveBookingService;
    final TravelConnectionBookingService travelConnectionBookingService;
    final DowntownBookingService downtownBookingService;
    final ChameleonTransferBookingService chameleonTransferBookingService;
    final ChameleonHotelBookingService chameleonHotelBookingService;
    final EmailService emailService;
    final BookingeventBevRepository bookingeventBevRepository;
    final BookingflightBflRepository bookingflightBflRepository;
    final BookinghotelBhlRepository bookinghotelBhlRepository;
    final BookingDailyTourBkdRepository bookingDailyTourBkdRepository;
    final BookingTransferBktRepository bookingTransferBktRepository;
    final ChameleonDailyTourBookingService chameleonDailyTourBookingService;
    final CancelService cancelService;
    final BookingreviewBkrRepository bookingreviewBkrRepository;

    public BookingService(WebClient.Builder webClientPayment, CompanyuserCouRepository companyuserCouRepository,
                          EventRepository eventRepository, LibraryConverterCommons libraryConverterCommons, CalculatedPriceRepository calculatedPriceRepository,
                          RestTemplate restTemplate, OneClicketBookingService oneClicketBookingService, TravelConnectionBookingService travelConnectionBookingService,
                          BookingBokRepository bookingBokRepository, VictoryLiveBookingService victoryLiveBookingService, DowntownBookingService downtownBookingService, ChameleonTransferBookingService chameleonTransferBookingService, ChameleonHotelBookingService chameleonHotelBookingService, EmailService emailService, BookingeventBevRepository bookingeventBevRepository, BookingflightBflRepository bookingflightBflRepository, BookinghotelBhlRepository bookinghotelBhlRepository, BookingDailyTourBkdRepository bookingDailyTourBkdRepository, BookingTransferBktRepository bookingTransferBktRepository, ChameleonDailyTourBookingService chameleonDailyTourBookingService, CancelService cancelService, BookingreviewBkrRepository bookingreviewBkrRepository) {
        this.webClientPayment = webClientPayment.baseUrl(this.paymentGatewayURL).build();
        this.companyuserCouRepository = companyuserCouRepository;
        this.eventRepository = eventRepository;
        this.libraryConverterCommons = libraryConverterCommons;
        this.calculatedPriceRepository = calculatedPriceRepository;
        this.restTemplate = restTemplate;
        this.oneClicketBookingService = oneClicketBookingService;
        this.travelConnectionBookingService = travelConnectionBookingService;
        this.bookingBokRepository = bookingBokRepository;
        this.victoryLiveBookingService = victoryLiveBookingService;
        this.downtownBookingService = downtownBookingService;
        this.chameleonTransferBookingService = chameleonTransferBookingService;
        this.chameleonHotelBookingService = chameleonHotelBookingService;
        //   this.emailService = emailService;
        this.emailService = emailService;
        this.bookingeventBevRepository = bookingeventBevRepository;
        this.bookingflightBflRepository = bookingflightBflRepository;
        this.bookinghotelBhlRepository = bookinghotelBhlRepository;
        this.bookingDailyTourBkdRepository = bookingDailyTourBkdRepository;
        this.bookingTransferBktRepository = bookingTransferBktRepository;
        this.chameleonDailyTourBookingService = chameleonDailyTourBookingService;
        this.cancelService = cancelService;
        this.bookingreviewBkrRepository = bookingreviewBkrRepository;
    }

    private void validateBookingRequest(DefaultRecord.BookingRequest bookingRequest) {
        companyuserCou = companyuserCouRepository.findByCompanyuserCou(bookingRequest.companyId(), bookingRequest.userId());
        if (companyuserCou == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Username not found");

        if ((bookingRequest.payment().type().equals(Constants.PAYMENT_TYPE.CREDIT_CARD)) &&
                (companyuserCou.getCompanyCom().getComPaymenttype().equals(Constants.PAYMENT_TYPE.INVOICED.code)))
            throw new ChameleonException(HttpStatus.BAD_REQUEST, "Company com payment type not supported");

        if ((bookingRequest.payment().type().equals(Constants.PAYMENT_TYPE.CREDIT_CARD)) &&
                (bookingRequest.payment().card() == null))
            throw new ChameleonException(HttpStatus.BAD_REQUEST, "Card payment type not informed");
    }

    protected String returnKeyCloakToken() {
        RestTemplate restTemplate1 = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("client_id", this.clientIdInternalOauth);
        map.add("username", this.usernameInternalOauth);
        map.add("password", this.passwordInternalOauth);
        map.add("scope", "openid");
        map.add("grant_type", "password");

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(map, headers);

        ResponseEntity<DefaultRecord.TokenAccess> response =
                restTemplate1.exchange(this.oauth2URL + "/protocol/openid-connect/token",
                        HttpMethod.POST,
                        entity,
                        DefaultRecord.TokenAccess.class);

        if (response.getBody() != null) {
            DefaultRecord.TokenAccess tokenAccess = response.getBody();
            this.token = "Bearer " + tokenAccess.access_token();
            return "Bearer " + tokenAccess.access_token();
        }

        return "";
    }

    private void initializeBookingBok(String ipAddress, DefaultRecord.BookingRequest bookingRequest) {
        this.bookingBok = new BookingBok();
        this.bookingBok.setId(UUID.randomUUID());
        this.bookingBok.setBokReference(LibraryCommons.gerenateRandonToken(8));
        this.bookingBok.setBokStatus(Constants.BOOKING_STATUS.CONFIRMED.codeToSave);
        this.bookingBok.setBokCreate(LocalDateTime.now());
        this.bookingBok.setBokLastupdate(LocalDateTime.now());
        this.bookingBok.setCompanyuserCou(this.companyuserCou);
        this.bookingBok.setBokObs(bookingRequest.comments());
        this.bookingBok.setBokPrivateObs(null);
        this.bookingBok.setBokRequestapi(LibraryCommons.returnJsonByRequest(bookingRequest));
        this.bookingBok.setBokIp(ipAddress);
    }

    public DefaultRecord.BookingResponse generateBooking(String ipAddress, DefaultRecord.BookingRequest bookingRequest) {
        DefaultRecord.BookingResponse bookingResponse = null;

        //With all data we need to validate and load all data
        validateBookingRequest(bookingRequest);

        //Create the basic BookingBok database
        initializeBookingBok(ipAddress, bookingRequest);

        if (bookingRequest.payment().type().equals(Constants.PAYMENT_TYPE.CREDIT_CARD)) {
            bookingResponse = makeBookingByCreditCard(bookingRequest);
        } else if (bookingRequest.payment().type().equals(Constants.PAYMENT_TYPE.INVOICED)) {
            bookingResponse = makeBookingByInvoice(bookingRequest);
        }

        if ((bookingResponse != null) && (bookingResponse.message() == null)) {//Now we need to call the financial method to process all AP, AR and Commission
            callFinancial(bookingResponse);

            bookingResponse = readBooking(this.bookingBok.getCompanyuserCou().getId().getCouCompany(),
                    this.bookingBok.getCompanyuserCou().getId().getCouId(),
                    this.bookingBok.getId());
            if (bookingResponse == null)
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Booking not found");

            if (!CollectionUtils.isEmpty(bookingBok.getBookinghotelBkhs()) ||
                    !CollectionUtils.isEmpty(bookingBok.getBookingtransferBkts()) ||
                    !CollectionUtils.isEmpty(bookingBok.getBookingeventBevs()) ||
                    !CollectionUtils.isEmpty(bookingBok.getBookingflightBfls())) {

                this.emailService.sendEmailConfirmation(new DefaultRecord.EmailConfirmationBookingRequest(
                        this.bookingBok.getCompanyuserCou().getId().getCouCompany(),
                        this.bookingBok.getCompanyuserCou().getId().getCouId(),
                        this.bookingBok.getId(),
                        new DefaultRecord.SendEmailConfig(
                                this.bookingBok.getCompanyuserCou().getCouEmail(),
                                null,
                                "alex@chameleon.global,felipe.martins@chameleon.global"
                        )
                ));
            }
        }

        //We need to process the booking Read to get all informatio
        return bookingResponse;
    }

    private void callFinancial(DefaultRecord.BookingResponse bookingResponse) {
        if (this.token == null)
            this.token = returnKeyCloakToken();

        DefaultRecord.FinancialRequest financialRequest = new DefaultRecord.FinancialRequest(
                bookingResponse.id(),
                false
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", this.token);

        DefaultRecord.Financial financialResponse = restTemplate.exchange(
                this.financialURL + "/create",
                HttpMethod.POST,
                new HttpEntity<>(financialRequest, headers),
                DefaultRecord.Financial.class
        ).getBody();

        if (financialResponse.message() == null)
            log.info("Financial call successful!");
        else
            log.error("Financial call failed: " + financialResponse.message());
    }

    public DefaultRecord.PaymentResponse authorizeBooking(DefaultRecord.BookingRequest bookingRequest) {
        // Request body as a POJO (or use a Map/String)
        DefaultRecord.PaymentRequest paymentRequest = new DefaultRecord.PaymentRequest(
                bookingRequest.companyId().toString(),
                this.bookingBok.getBokReference(),
                new DefaultRecord.CardPayment(
                        bookingRequest.payment().card().holder(),
                        bookingRequest.payment().card().number(),
                        bookingRequest.payment().card().expiryMonth(),
                        bookingRequest.payment().card().expiryYear(),
                        bookingRequest.payment().card().cvv(),
                        bookingRequest.payment().card().address().country(),
                        bookingRequest.payment().card().address().address(),
                        bookingRequest.payment().card().address().postalCode(),
                        bookingRequest.total().currency(),
                        bookingRequest.total().amount()
                )
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", this.token);

        DefaultRecord.PaymentResponse paymentResponse = restTemplate.exchange(
                this.paymentGatewayURL + "/authorize",
                HttpMethod.POST,
                new HttpEntity<>(paymentRequest, headers),
                DefaultRecord.PaymentResponse.class
        ).getBody();

        return paymentResponse;
    }

    public DefaultRecord.ChargeAndRefundResponse charge(DefaultRecord.PaymentResponse paymentResponse) {
        DefaultRecord.ChargeAndRefundRequest chargeAndRefundRequest = new DefaultRecord.ChargeAndRefundRequest(
                paymentResponse.companyId(),
                paymentResponse.authorization().id()
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", this.token);

        DefaultRecord.ChargeAndRefundResponse chargeAndRefundResponse = restTemplate.exchange(
                this.paymentGatewayURL + "/charge",
                HttpMethod.POST,
                new HttpEntity<>(chargeAndRefundRequest, headers),
                DefaultRecord.ChargeAndRefundResponse.class
        ).getBody();

        return chargeAndRefundResponse;
    }

    public DefaultRecord.ChargeAndRefundResponse refund(DefaultRecord.PaymentResponse paymentResponse) {
        DefaultRecord.ChargeAndRefundRequest chargeAndRefundRequest = new DefaultRecord.ChargeAndRefundRequest(
                paymentResponse.companyId(),
                paymentResponse.authorization().id()
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", this.token);

        DefaultRecord.ChargeAndRefundResponse chargeAndRefundResponse = restTemplate.exchange(
                this.paymentGatewayURL + "/refund",
                HttpMethod.POST,
                new HttpEntity<>(chargeAndRefundRequest, headers),
                DefaultRecord.ChargeAndRefundResponse.class
        ).getBody();

        return chargeAndRefundResponse;
    }

    public DefaultRecord.BookingResponse makeBookingByCreditCard(DefaultRecord.BookingRequest bookingRequest) {
        DefaultRecord.BookingResponse bookingResponse = null;

        //We need to process all payment process to make a booking (Authorization, MakeBooking, Charge otherwise Refund)
        returnKeyCloakToken();

        if (this.token != null) {
            //Get the Authorization
            DefaultRecord.PaymentResponse paymentResponse = authorizeBooking(bookingRequest);
            if (paymentResponse.authorization().status().equals(Constants.PAYMENT_GATEWAY_STATUS.AUTHORIZED)) {
                try {
                    //Make the booking, with all products and integrations
                    Constants.BOOKING_STATUS bookingStatus = createProductsBooking(bookingRequest);
                    if (bookingStatus.equals(Constants.BOOKING_STATUS.CONFIRMED)) {
                        //Make the Charge
                        DefaultRecord.ChargeAndRefundResponse chargeAndRefundResponse = charge(paymentResponse);

                        if (chargeAndRefundResponse.status().equals(Constants.PAYMENT_GATEWAY_STATUS.CHARGED)) {
                            //Create the booking payment to the CC
                            createBookingPayment(bookingRequest, paymentResponse, Constants.PAYMENT_TYPE.CREDIT_CARD, Constants.PAID_STATUS.PAID);

                            //Save all information
                            bookingResponse = saveBookingAfterLoadProducts();
                        }
                    } else {
                        bookingResponse = new DefaultRecord.BookingResponse(
                                UUID.randomUUID(),
                                null,
                                Constants.BOOKING_STATUS.ERROR,
                                null,
                                null,
                                null,
                                null,
                                null,
                                null,
                                null,
                                null,
                                null,
                                null,
                                null,
                                null,
                                new DefaultRecord.Message(
                                        Constants.MESSAGE_TYPES.ERROR,
                                        "ERROR_BOOKING_PRODUCTS",
                                        "Error create booking on products",
                                        LocalDateTime.now()
                                ),
                                null
                        );
                    }
                } catch (Exception e) {
                    //On Error make the Refund
                    refund(paymentResponse);

                    log.error(e.getMessage());

                    bookingResponse = new DefaultRecord.BookingResponse(
                            UUID.randomUUID(),
                            null,
                            Constants.BOOKING_STATUS.ERROR,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            new DefaultRecord.Message(
                                    Constants.MESSAGE_TYPES.ERROR,
                                    "ERROR_BOOKING",
                                    e.getMessage(),
                                    LocalDateTime.now()
                            ),
                            null
                    );
                }
            } else {
                bookingResponse = new DefaultRecord.BookingResponse(
                        UUID.randomUUID(),
                        null,
                        Constants.BOOKING_STATUS.ERROR,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        new DefaultRecord.Message(
                                Constants.MESSAGE_TYPES.ERROR,
                                paymentResponse.authorization().status().toString(),
                                paymentResponse.authorization().detailMessage(),
                                LocalDateTime.now()
                        ),
                        null
                );
            }
        }

        return bookingResponse;
    }

    private DefaultRecord.BookingResponse saveBookingAfterLoadProducts() {
        //Rebuild all product id
        rebuildIdForProducts();

        this.bookingBokRepository.saveAndFlush(this.bookingBok);

        return new DefaultRecord.BookingResponse(
                this.bookingBok.getId(),
                this.bookingBok.getBokReference(),
                Constants.BOOKING_STATUS.PENDING,
                this.bookingBok.getBokCreate(),
                this.bookingBok.getBokLastupdate(),
                new DefaultRecord.BookedBy(
                        new DefaultRecord.Company(this.bookingBok.getCompanyuserCou().getCompanyCom().getId().getComId(),
                                this.bookingBok.getCompanyuserCou().getCompanyCom().getId().getComSequence(),
                                this.bookingBok.getCompanyuserCou().getCompanyCom().getComName()),
                        this.bookingBok.getCompanyuserCou().getId().getCouId(),
                        this.bookingBok.getCompanyuserCou().getCouFirstname() + " " + this.bookingBok.getCompanyuserCou().getCouLastname()
                ),
                this.bookingBok.getBokObs(),
                null,
                this.bookingBok.getBokIp(),
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null
        );
    }

    private void rebuildIdForProducts() {
        if (this.bookingBok != null) {
            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingeventBevs())) {
                AtomicInteger indexItem = new AtomicInteger(0);
                this.bookingBok.getBookingeventBevs().forEach(bookingeventBev -> {
                    bookingeventBev.getId().setBevBooking(bookingBok.getId());
                    bookingeventBev.setBevSequence(indexItem.get());

                    bookingeventBev.getBookingeventpriceBeps().forEach(bookingeventpriceBep -> {
                        bookingeventpriceBep.getId().setBepBooking(bookingBok.getId());
                        bookingeventpriceBep.setBookingeventBev(new BookingeventBev(bookingeventBev.getId()));
                    });

                    bookingeventBev.getBookingeventguestBegs().forEach(bookingeventguestBeg -> {
                        bookingeventguestBeg.getId().setBegBooking(bookingBok.getId());
                        bookingeventguestBeg.setBookingeventBev(new BookingeventBev(bookingeventBev.getId()));
                    });

                    bookingeventBev.setBevBooking(new BookingBok(bookingBok.getId()));

                    indexItem.getAndIncrement();
                });
            }

            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingflightBfls())) {
                AtomicInteger indexItem = new AtomicInteger(0);
                this.bookingBok.getBookingflightBfls().forEach(bookingFlight -> {
                    bookingFlight.getId().setBflBooking(bookingBok.getId());
                    bookingFlight.setBflSequence(indexItem.get());

                    bookingFlight.setBflBooking(new BookingBok(bookingBok.getId()));

                    bookingFlight.getBookingflightsegmentBfs().forEach(
                            bookingSegmentBf -> bookingSegmentBf.getId().setBfsBooking(bookingBok.getId()));

                    bookingFlight.getBookingflightguestBfgs().forEach(bookingFlightGuestBfg -> {
                        bookingFlightGuestBfg.getId().setBfgBooking(bookingBok.getId());
                        bookingFlightGuestBfg.getBookingflightBfl().getId().setBflBooking(bookingBok.getId());
                    });

                    bookingFlight.getBookingflightfarebasesBffs().forEach(
                            bookingFlightFarebasesBff -> bookingFlightFarebasesBff.getId().setBffBooking(bookingBok.getId()));

                    bookingFlight.getBookingflightfarebasesBffs().forEach(
                            bookingFlightFarebasesBff -> bookingFlightFarebasesBff.getId().setBffBooking(bookingBok.getId()));

                    bookingFlight.getBookingflightpriceBfps().forEach(bookingflightpriceBfp -> bookingflightpriceBfp.getId().setBfpBooking(bookingBok.getId()));

                    indexItem.getAndIncrement();
                });
            }

            if (!CollectionUtils.isEmpty(this.bookingBok.getBookinghotelBkhs())) {
                AtomicInteger indexItem = new AtomicInteger(0);
                this.bookingBok.getBookinghotelBkhs().forEach(bookinghotelBkh -> {
                    bookinghotelBkh.getId().setBkhBooking(bookingBok.getId());
                    bookinghotelBkh.getBkhBooking().setId(bookingBok.getId());
                    bookinghotelBkh.setBkhSequence(indexItem.get());

                    bookinghotelBkh.getBookinghotelroomBhrs().forEach(bookinghotelroomBhr -> {
                        bookinghotelroomBhr.getId().setBhrBooking(bookingBok.getId());

                        bookinghotelroomBhr.getBookinghotelroomguestBrgs().forEach(bookingHotelroomguestBrg -> {
                            bookingHotelroomguestBrg.getId().setBrgBooking(bookingBok.getId());
                        });
                    });

                    bookinghotelBkh.getBookinghotelpriceBhps().forEach(bookinghotelpriceBhp -> bookinghotelpriceBhp.getId().setBhpBooking(bookingBok.getId()));

                    indexItem.getAndIncrement();
                });
            }

            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingtransferBkts())) {
                AtomicInteger indexItem = new AtomicInteger(0);
                this.bookingBok.getBookingtransferBkts().forEach(bookingtransferBkt -> {
                    bookingtransferBkt.getId().setBktBooking(bookingBok.getId());
                    bookingtransferBkt.setBktSequence(indexItem.get());

                    bookingtransferBkt.getBookingtransferguestBtgs().forEach(bookingTransferguestBtg -> {
                        bookingTransferguestBtg.getId().setBtgBooking(bookingBok.getId());
                    });

                    bookingtransferBkt.getBookingtransferpriceBtps().forEach(bookingTransferpriceBtp -> bookingTransferpriceBtp.getId().setBtpBooking(bookingBok.getId()));

                    indexItem.getAndIncrement();
                });
            }

            if (!CollectionUtils.isEmpty(this.bookingBok.getBookingdailytourBkds())) {
                AtomicInteger indexItem = new AtomicInteger(0);
                this.bookingBok.getBookingdailytourBkds().forEach(bookingDailyTourBkds -> {
                    bookingDailyTourBkds.getId().setBkdBooking(bookingBok.getId());
                    bookingDailyTourBkds.setBkdSequence(indexItem.get());

                    bookingDailyTourBkds.getBookingdailytourguestBdgs().forEach(bookingDailyTourguestBdg -> {
                        bookingDailyTourguestBdg.getId().setBdgBooking(bookingBok.getId());
                    });

                    bookingDailyTourBkds.getBookingdailytourpriceBdps().forEach(
                            bookingDailyTourpriceBdp -> bookingDailyTourpriceBdp.getId().setBdpBooking(bookingBok.getId())
                    );

                    indexItem.getAndIncrement();
                });
            }
        }
    }

    private Constants.BOOKING_STATUS createProductsBooking(DefaultRecord.BookingRequest bookingRequest) {
        try {
            if (!CollectionUtils.isEmpty(bookingRequest.flights())) {
                log.info("Booking Flight Started");
                createProductsFlight(bookingRequest.companyId(), bookingRequest.userId(), bookingRequest.comments(), bookingRequest.flights(), cancelService);
                log.info("Booking Flight Finished");
            }
        } catch (Exception e) {
            cancelFlightOnError(downtownBookingService, cancelService, bookingRequest);

            log.error("Booking Flight Failed - {}", e.getMessage());

            return Constants.BOOKING_STATUS.ERROR;
        }

        try {
            if (!CollectionUtils.isEmpty(bookingRequest.hotels())) {
                log.info("Booking Hotel Started");
                createProductsHotels(bookingRequest.companyId(), bookingRequest.userId(), bookingRequest.comments(), bookingRequest.hotels(), cancelService);
                log.info("Booking Hotel Finished");
            }
        } catch (Exception e) {
            cancelFlightOnError(downtownBookingService, cancelService, bookingRequest);
            cancelServiceHotelOnError(chameleonHotelBookingService, cancelService, bookingRequest);

            log.error("Booking Hotel Failed - {}", e.getMessage());

            return Constants.BOOKING_STATUS.ERROR;
        }

        try {
            if (!CollectionUtils.isEmpty(bookingRequest.dailyTours())) {
                log.info("Booking DailyTour Started");
                createProductsDailyTours(bookingRequest.companyId(), bookingRequest.userId(), bookingRequest.comments(), bookingRequest.dailyTours(), cancelService);
                log.info("Booking DailyTour Finished");
            }
        } catch (Exception e) {
            cancelFlightOnError(downtownBookingService, cancelService, bookingRequest);
            cancelServiceHotelOnError(chameleonHotelBookingService, cancelService, bookingRequest);
            cancelDailyTourOnError(chameleonDailyTourBookingService, cancelService, bookingRequest);

            log.error("Booking DailyTour Failed - {}", e.getMessage());

            return Constants.BOOKING_STATUS.ERROR;
        }

        try {
            if (!CollectionUtils.isEmpty(bookingRequest.transfers())) {
                log.info("Booking Transfer Started");
                createProductsTransfers(bookingRequest.companyId(), bookingRequest.userId(), bookingRequest.comments(), bookingRequest.transfers(), cancelService);
                log.info("Booking Transfer Finished");
            }
        } catch (Exception e) {
            cancelFlightOnError(downtownBookingService, cancelService, bookingRequest);
            cancelServiceHotelOnError(chameleonHotelBookingService, cancelService, bookingRequest);
            cancelDailyTourOnError(chameleonDailyTourBookingService, cancelService, bookingRequest);
            cancelTransferOnError(chameleonTransferBookingService, cancelService, bookingRequest);

            log.error("Booking Transfer Failed - {}", e.getMessage());

            return Constants.BOOKING_STATUS.ERROR;
        }

        try {
            if (!CollectionUtils.isEmpty(bookingRequest.events())) {
                log.info("Booking Event Started");
                createProductsBookingEvent(bookingRequest.companyId(), bookingRequest.userId(), bookingRequest.comments(), bookingRequest.events(), cancelService);
                log.info("Booking Event Finished");
            }
        } catch (Exception e) {
            cancelAll(chameleonHotelBookingService, chameleonDailyTourBookingService, chameleonTransferBookingService, downtownBookingService, cancelService, bookingRequest);

            log.error("Booking Event Failed - {}", e.getMessage());

            return Constants.BOOKING_STATUS.ERROR;
        }

        return Constants.BOOKING_STATUS.CONFIRMED;
    }

    private void createProductsDailyTours(UUID companyId, UUID userId, String comments, List<DailyTour> dailyTours, CancelService cancelService) {
        dailyTours.forEach(dailyTour -> {
            Optional<CalculatedPrice> calculatedPrice = calculatedPriceRepository.findById(
                    dailyTour.getRates().getRate().getFirst().getMoney().getRateId());

            if (calculatedPrice.isPresent()) {
                List<BookingdailytourBkd> bookingdailytourBkds = null;

                try {
                    chameleonDailyTourBookingService.supplierHubId = Constants.INTEGRATOR.CHAMELEONGLOBAL.code;
                    chameleonDailyTourBookingService.companyId = companyId.toString();
                    chameleonDailyTourBookingService.userId = userId.toString();

                    bookingdailytourBkds = chameleonDailyTourBookingService.makeBookingDailyTour(companyId, comments,
                            dailyTour, calculatedPrice.get());
                } catch (Exception e) {
                    log.error("createProductsDailyTours error");
                    throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking failed");
                }

                if (bookingdailytourBkds != null) {
                    if (this.bookingBok.getBookingdailytourBkds() == null)
                        this.bookingBok.setBookingdailytourBkds(new HashSet<>());
                    cancelService.setBookingdailytourBkd(bookingdailytourBkds);

                    bookingdailytourBkds.forEach(bookingDailyTour -> {

                        bookingDailyTour.getId().setBkdBooking(bookingBok.getId());
                        bookingDailyTour.setBkdSequence(this.bookingBok.getBookingtransferBkts().size());
                        bookingDailyTour.setBkdBooking(new BookingBok(bookingBok.getId()));

                        bookingDailyTour.getBookingdailytourguestBdgs().forEach(bookingdailytourguestBdg -> {
                            bookingdailytourguestBdg.getId().setBdgBooking(bookingBok.getId());
                        });

                        bookingDailyTour.getBookingdailytourpriceBdps().forEach(bookingdailytourpriceBdp -> {
                            bookingdailytourpriceBdp.getId().setBdpBooking(bookingBok.getId());
                        });

                        this.bookingBok.getBookingdailytourBkds().add(bookingDailyTour);
                    });
                }
            }
        });
    }

    private void createProductsTransfers(UUID companyId, UUID userId, String comments, List<TransferItemAvail> transferItemAvails, CancelService cancelService) {
        transferItemAvails.forEach(transferItemAvail -> {
            Optional<CalculatedPrice> calculatedPrice = calculatedPriceRepository.findById(
                    transferItemAvail.getRates().getRate().getFirst().getMoney().getRateId());

            if (calculatedPrice.isPresent()) {
                List<BookingtransferBkt> bookingtransferBkt = null;
                try {
                    chameleonTransferBookingService.supplierHubId = Constants.INTEGRATOR.CHAMELEONGLOBAL.code;
                    chameleonTransferBookingService.companyId = companyId.toString();
                    chameleonTransferBookingService.userId = userId.toString();

                    bookingtransferBkt = chameleonTransferBookingService.makeBookingTransfer(companyId, comments, transferItemAvail, calculatedPrice.get());
                } catch (Exception e) {
                    log.error("createProductsTransfers error");
                    throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking failed on Transfer");
                }

                if (bookingtransferBkt != null) {
                    if (this.bookingBok.getBookingtransferBkts() == null)
                        this.bookingBok.setBookingtransferBkts(new HashSet<>());
                    cancelService.setBookingtransferBkt(bookingtransferBkt);

                    bookingtransferBkt.forEach(transferItemBkt -> {
                        transferItemBkt.getId().setBktBooking(bookingBok.getId());
                        transferItemBkt.setBktSequence(this.bookingBok.getBookingtransferBkts().size());
                        transferItemBkt.setBktBooking(new BookingBok(bookingBok.getId()));

                        transferItemBkt.getBookingtransferguestBtgs().forEach(bookingTransferguestBtg -> {
                            bookingTransferguestBtg.getId().setBtgBooking(bookingBok.getId());
                        });

                        this.bookingBok.getBookingtransferBkts().add(transferItemBkt);
                    });
                }
            }
        });
    }

    private void createProductsHotels(UUID companyId, UUID userId, String comments, List<Hotel> hotels, CancelService cancelService) {
        hotels.forEach(hotel -> {
            Optional<CalculatedPrice> calculatedPrice = calculatedPriceRepository.findById(
                    hotel.getAvailableRooms().getAvailableRoom().stream().findFirst().orElseThrow(() -> new RuntimeException("Rate ID not found"))
                            .getRoom().stream().findFirst().orElseThrow(() -> new RuntimeException("Calculated price not found")).
                            getMoney().
                            getRateId()
            );

            if (calculatedPrice.isPresent()) {

                chameleonHotelBookingService.supplierHubId = Constants.INTEGRATOR.CHAMELEONGLOBAL.code;
                chameleonHotelBookingService.companyId = companyId.toString();
                chameleonHotelBookingService.userId = userId.toString();
                try {
                    BookinghotelBkh bookinghotelBkh = chameleonHotelBookingService.makeBookingHotel(companyId, comments, hotel, calculatedPrice.get());

                    if (bookinghotelBkh != null && hotel.getAddress() != null && hotel.getAddress().getLatitude() != null && hotel.getAddress().getLongitude() != null) {
                        bookinghotelBkh.setBkhLatitude(Double.valueOf(hotel.getAddress().getLatitude()));
                        bookinghotelBkh.setBkhLongitude(Double.valueOf(hotel.getAddress().getLongitude()));
                        cancelService.setBookinghotelBkh(bookinghotelBkh);
                    }

                    if (bookinghotelBkh != null) {
                        if (this.bookingBok.getBookinghotelBkhs() == null)
                            this.bookingBok.setBookinghotelBkhs(new HashSet<>());

                        //Update the sequence item
                        bookinghotelBkh.getId().setBkhBooking(this.bookingBok.getId());
                        bookinghotelBkh.setBkhSequence(this.bookingBok.getBookinghotelBkhs().size());
                        bookinghotelBkh.getBkhBooking().setId(this.bookingBok.getId());

                        this.bookingBok.getBookinghotelBkhs().add(bookinghotelBkh);
                    }
                } catch (Exception e) {
                    log.error("createProductsHotels error: {}", e.getMessage());
                    throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking failed");
                }
            }
        });

    }

    private void createProductsFlight(UUID companyId, UUID userId, String comments, List<DefaultRecord.FlightBookingSetRequest> flights, CancelService cancelService) {
        flights.forEach(flightBookingSetRequest -> {
            Optional<CalculatedPrice> calculatedPrice = calculatedPriceRepository.findById(
                    flightBookingSetRequest.flightRequest().getOffer().getMoney().getRateId());

            if (calculatedPrice.isPresent()) {
                downtownBookingService.companyId = companyId.toString();
                downtownBookingService.userId = userId.toString();
                try {
                    BookingflightBfl bookingflightBfl = downtownBookingService.makeBookingFlight(companyId, comments,
                            flightBookingSetRequest, calculatedPrice.get());

                    if (bookingflightBfl != null) {
                        if (this.bookingBok.getBookingflightBfls() == null)
                            this.bookingBok.setBookingflightBfls(new HashSet<>());
                        cancelService.setBookingflightBfl(bookingflightBfl);

                        //Update the sequence item
                        bookingflightBfl.getId().setBflBooking(this.bookingBok.getId());
                        bookingflightBfl.setBflSequence(this.bookingBok.getBookingflightBfls().size());

                        this.bookingBok.getBookingflightBfls().add(bookingflightBfl);
                    }
                } catch (Exception e) {
                    log.error("CreateProductsFlight error - {}", e.getMessage());
                    throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking failed");
                }
            }
        });
    }

    private void createProductsBookingEvent(UUID companyId, UUID userId, String comments, List<DefaultRecord.EventBooking> events, CancelService cancelService) {
        events.forEach(eventRequest -> {
            Event event = eventRepository.findByCompanyCompanyIdAndId(companyId.toString(), eventRequest.id().toString());
            Optional<CalculatedPrice> calculatedPrice = calculatedPriceRepository.findById(eventRequest.rateId().toString());

            if ((event != null) && (calculatedPrice.isPresent())) {
                MainBookingServiceIntegration mainBookingServiceIntegration = null;
                if (event.getIntegrator().getName().equals(Constants.INTEGRATOR.TRAVEL_CONNECTION.code)) {
                    mainBookingServiceIntegration = this.travelConnectionBookingService;
                } else if (event.getIntegrator().getName().equals(Constants.INTEGRATOR.ONE_CLICKET.code)) {
                    mainBookingServiceIntegration = this.oneClicketBookingService;
                } else if (event.getIntegrator().getName().equals(Constants.INTEGRATOR.VICTORYLIVE.code)) {
                    mainBookingServiceIntegration = this.victoryLiveBookingService;
                }

                if (mainBookingServiceIntegration != null) {
                    mainBookingServiceIntegration.companyId = companyId.toString();
                    mainBookingServiceIntegration.userId = userId.toString();

                    try {
                        BookingeventBev bookingeventBev = mainBookingServiceIntegration.makeBookingEvent(comments, eventRequest, event, calculatedPrice.get());
                        if (bookingeventBev != null) {
                            if (this.bookingBok.getBookingeventBevs() == null)
                                this.bookingBok.setBookingeventBevs(new HashSet<>());

                            //Update the sequence item
                            bookingeventBev.getId().setBevBooking(this.bookingBok.getId());
                            bookingeventBev.setBevSequence(this.bookingBok.getBookingeventBevs().size());

                            this.bookingBok.getBookingeventBevs().add(bookingeventBev);
                        }
                    } catch (Exception e) {
                        log.error("CreateProductsBookingEvent error: {}", e);

                        throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking failed ");
                    }
                }
            }
        });
    }

    public DefaultRecord.BookingResponse makeBookingByInvoice(DefaultRecord.BookingRequest bookingRequest) {
        DefaultRecord.BookingResponse bookingResponse = null;
        //Make the booking, with all products and integrations
        createProductsBooking(bookingRequest);

        //Create the booking payment to the CC
        createBookingPayment(bookingRequest, null, Constants.PAYMENT_TYPE.INVOICED, Constants.PAID_STATUS.NOT_PAID);

        //Save all information
        bookingResponse = saveBookingAfterLoadProducts();


        return bookingResponse;
    }


    private void createBookingPayment(DefaultRecord.BookingRequest bookingRequest,
                                      DefaultRecord.PaymentResponse paymentResponse,
                                      Constants.PAYMENT_TYPE paymentType,
                                      Constants.PAID_STATUS paidStatus) {
        if (this.bookingBok.getBookingpaymentBkps() == null) {
            this.bookingBok.setBookingpaymentBkps(new HashSet<>());
        }

        BookingpaymentBkp bookingpaymentBkps = new BookingpaymentBkp(
                new BookingpaymentBkpId(
                        this.bookingBok.getId(),
                        UUID.randomUUID()
                )
        );
        bookingpaymentBkps.setBkpBooking(new BookingBok(this.bookingBok.getId()));
        bookingpaymentBkps.setBkpStatus(paidStatus.toSaveCode);
        bookingpaymentBkps.setBkpDate(LocalDate.now());
        bookingpaymentBkps.setBkpPaidby(paymentType.toSaveCode);
        bookingpaymentBkps.setBkpCurrency(bookingRequest.total().currency());
        bookingpaymentBkps.setBkpAmount(bookingRequest.total().amount());

        if (paymentType == Constants.PAYMENT_TYPE.CREDIT_CARD) {
            bookingpaymentBkps.setBkpLastCreditCardNumber(bookingRequest.payment().card().number().substring(bookingRequest.payment().card().number().length() - 4));
            bookingpaymentBkps.setBkpAuthorization(paymentResponse.authorization().id());
            bookingpaymentBkps.setBkpProcesscode(paymentResponse.authorization().authorizationCode());
        }

        this.bookingBok.getBookingpaymentBkps().add(bookingpaymentBkps);
    }

    public DefaultRecord.BookingResponse readBooking(UUID companyId, UUID userId, UUID bookingId) {
        DefaultRecord.BookingResponse bookingResponse = null;

        BookingBok bokRead = bookingBokRepository.findBookingBok(companyId, userId, bookingId);
        if (bokRead == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Booking Not Found");

        List<DefaultRecord.EventBooked> events = null;
        if (bokRead.getBookingeventBevs() != null)
            events = new ArrayList<>(bokRead.getBookingeventBevs().stream().map(libraryConverterCommons::convertToEventBooked).toList());

        List<DefaultRecord.FlightBooked> flights = null;
        if (bokRead.getBookingflightBfls() != null)
            flights = new ArrayList<>(bokRead.getBookingflightBfls().stream().map(libraryConverterCommons::converToFlightBooked).toList());

        List<DefaultRecord.Transfer> transfers = null;
        if (bokRead.getBookingtransferBkts() != null)
            transfers = new ArrayList<>(bokRead.getBookingtransferBkts().stream().map(libraryConverterCommons::convertToTransfer).toList());

        List<DefaultRecord.HotelBooked> hotelBookeds = null;
        if (bokRead.getBookinghotelBkhs() != null)
            hotelBookeds = new ArrayList<>(bokRead.getBookinghotelBkhs().stream().map(libraryConverterCommons::convertToHotelBooked).toList());

        List<DefaultRecord.DailyTourBooked> dailyTourBookeds = null;
        if (bokRead.getBookingdailytourBkds() != null)
            dailyTourBookeds = new ArrayList<>(bokRead.getBookingdailytourBkds().stream().map(libraryConverterCommons::convertToDailyTourBooked).toList());

        List<DefaultRecord.PaymentReceived> paymentReceived = null;
        if (bokRead.getBookingpaymentBkps() != null)
            paymentReceived = new ArrayList<>(bokRead.getBookingpaymentBkps().stream().map(this::convertToPaymentReceived).toList());

        List<DefaultRecord.Review> reviews = null;
        if (bokRead.getBookingreviewBkrs() != null)
            reviews = new ArrayList<>(bokRead.getBookingreviewBkrs().stream().map(libraryConverterCommons::convertToReview).toList());

        bookingResponse = new DefaultRecord.BookingResponse(
                bokRead.getId(),
                bokRead.getBokReference(),
                Arrays.stream(Constants.BOOKING_STATUS.values())
                        .filter(e -> e.codeToSave.equals(bokRead.getBokStatus()))
                        .findFirst().orElse(Constants.BOOKING_STATUS.PENDING),
                bokRead.getBokCreate(),
                bokRead.getBokLastupdate(),
                new DefaultRecord.BookedBy(
                        new DefaultRecord.Company(bokRead.getCompanyuserCou().getCompanyCom().getId().getComId(),
                                bokRead.getCompanyuserCou().getCompanyCom().getId().getComSequence(),
                                bokRead.getCompanyuserCou().getCompanyCom().getComName()),
                        bokRead.getCompanyuserCou().getId().getCouId(),
                        bokRead.getCompanyuserCou().getCouFirstname() + " " + bokRead.getCompanyuserCou().getCouLastname()
                ),
                bokRead.getBokObs(),
                null,
                bokRead.getBokIp(),
                events,
                flights,
                transfers,
                hotelBookeds,
                dailyTourBookeds,
                paymentReceived,
                null,
                reviews
        );

        return bookingResponse;
    }

    private DefaultRecord.PaymentReceived convertToPaymentReceived(BookingpaymentBkp bookingpaymentBkp) {
        return new DefaultRecord.PaymentReceived(
                bookingpaymentBkp.getBkpBooking().getId(),
                bookingpaymentBkp.getBkpDate(),
                Arrays.stream(Constants.PAID_STATUS.values())
                        .filter(e -> e.toSaveCode.equals(bookingpaymentBkp.getBkpStatus()))
                        .findFirst().orElse(Constants.PAID_STATUS.NOT_PAID),
                Arrays.stream(Constants.PAYMENT_TYPE.values())
                        .filter(e -> e.toSaveCode.equals(bookingpaymentBkp.getBkpPaidby()))
                        .findFirst().orElse(Constants.PAYMENT_TYPE.INVOICED),
                bookingpaymentBkp.getBkpCurrency(),
                bookingpaymentBkp.getBkpAmount(),
                bookingpaymentBkp.getBkpLastCreditCardNumber(),
                bookingpaymentBkp.getBkpAuthorization(),
                bookingpaymentBkp.getBkpProcesscode(),
                bookingpaymentBkp.getBkpNote()
        );
    }

    public Page<DefaultRecord.MyBooking> myBookings(UUID companyId, UUID userId, Pageable pageable) {
        Page<BookingBok> myBookings = bookingBokRepository.findMyBookings(companyId, userId, pageable);

        return new PageImpl<>(new ArrayList<>(myBookings.stream().map(this::convertToMybooking).toList()),
                myBookings.getPageable(), myBookings.getTotalElements());
    }

    private DefaultRecord.MyBooking convertToMybooking(BookingBok bookingBok) {
        AtomicReference<LocalDate> eventDate = new AtomicReference<>();
        AtomicReference<String> eventName = new AtomicReference<>();

        if (bookingBok.getBookingeventBevs() != null) {
            bookingBok.getBookingeventBevs().stream().findFirst().ifPresent(bookingEvent -> {
                eventDate.set(bookingEvent.getBevEvent().getEveDate().toLocalDate());
                eventName.set(bookingEvent.getBevEvent().getEveNameEn());
            });
        }

        return new DefaultRecord.MyBooking(
                bookingBok.getId(),
                bookingBok.getBokReference(),
                Arrays.stream(Constants.BOOKING_STATUS.values())
                        .filter(e -> e.codeToSave.equals(bookingBok.getBokStatus()))
                        .findFirst().orElse(Constants.BOOKING_STATUS.PENDING),
                bookingBok.getBokCreate(),
                eventDate.get(),
                eventName.get()
        );
    }

    public DefaultRecord.BookingResponse cancelBooking(UUID companyId, UUID bookingId, UUID userId) {
        DefaultRecord.BookingResponse bookingResponse = null;

        companyuserCou = companyuserCouRepository.findByCompanyuserCou(companyId, userId);
        if (companyuserCou == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Username not found");

        BookingBok bokRead = bookingBokRepository.findBookingBok(companyId, userId, bookingId);
        if (bokRead == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Booking Not Found");

        if (!CollectionUtils.isEmpty(bokRead.getBookingdailytourBkds())) {
            chameleonDailyTourBookingService.supplierHubId = Constants.INTEGRATOR.CHAMELEONGLOBAL.code;
            chameleonDailyTourBookingService.companyId = companyId.toString();
            bokRead.getBookingdailytourBkds().forEach(bookingdailytourBkd -> {
                if (bookingdailytourBkd.getBkdStatus().equals(Constants.BOOKING_STATUS.CONFIRMED.codeToSave) &&
                        chameleonDailyTourBookingService.cancelBookingDailyTour(bookingdailytourBkd.getBkdIntegratorOrder()) != null) {
                    bookingdailytourBkd.setBkdStatus(Constants.BOOKING_STATUS.CANCELLED.codeToSave);
                    bookingDailyTourBkdRepository.saveAndFlush(bookingdailytourBkd);
                }
            });
        }

        if (!CollectionUtils.isEmpty(bokRead.getBookinghotelBkhs())) {
            chameleonHotelBookingService.supplierHubId = Constants.INTEGRATOR.CHAMELEONGLOBAL.code;
            chameleonHotelBookingService.companyId = companyId.toString();
            bokRead.getBookinghotelBkhs().forEach(bookinghotelBkh -> {
                if (bookinghotelBkh.getBkhStatus().equals(Constants.BOOKING_STATUS.CONFIRMED.codeToSave) &&
                        chameleonHotelBookingService.cancelBookingHotel(bookinghotelBkh.getBkhIntegratorOrder()) != null) {
                    bookinghotelBkh.setBkhStatus(Constants.BOOKING_STATUS.CANCELLED.codeToSave);
                    bookinghotelBhlRepository.saveAndFlush(bookinghotelBkh);
                }
            });
        }

        if (!CollectionUtils.isEmpty(bokRead.getBookingtransferBkts())) {
            chameleonTransferBookingService.supplierHubId = Constants.INTEGRATOR.CHAMELEONGLOBAL.code;
            chameleonTransferBookingService.companyId = companyId.toString();
            bokRead.getBookingtransferBkts().forEach(bookingtransferBkt -> {
                if (bookingtransferBkt.getBktStatus().equals(Constants.BOOKING_STATUS.CONFIRMED.codeToSave) &&
                        chameleonTransferBookingService.cancelBookingTransfer(bookingtransferBkt.getBktIntegratorOrder()) != null) {
                    bookingtransferBkt.setBktStatus(Constants.BOOKING_STATUS.CANCELLED.codeToSave);
                    bookingTransferBktRepository.saveAndFlush(bookingtransferBkt);
                }
            });
        }

        if (!CollectionUtils.isEmpty(bokRead.getBookingflightBfls())) {
            bokRead.getBookingflightBfls().forEach(bookingflightBfl -> {
                DefaultRecord.CancelBookingRequest cancelBookingRequest = new DefaultRecord.CancelBookingRequest(
                        bokRead.getCompanyuserCou().getCompanyCom().getId().getComId().toString(), bookingflightBfl.getBflIntegratorOrder()
                );
                if (bookingflightBfl.getBflStatus().equals(Constants.BOOKING_STATUS.CONFIRMED.codeToSave)
                        && downtownBookingService.cancelBookingFlight(cancelBookingRequest) != null) {
                    bookingflightBfl.setBflStatus(Constants.BOOKING_STATUS.CANCELLED.codeToSave);
                    bookingflightBflRepository.saveAndFlush(bookingflightBfl);
                }
                ;
            });
        }

        if (!CollectionUtils.isEmpty(bokRead.getBookingeventBevs())) {
            bokRead.getBookingeventBevs().forEach(bookingEventBev -> {
                if (bookingEventBev.getBevIntegrator().getCinSupplierhubid().equals(Constants.INTEGRATOR.VICTORYLIVE.code)) {
                    DefaultRecord.CancelBooking cancelBooking = victoryLiveBookingService.cancelBookingEvent(new DefaultRecord.CancelBookingRequest(companyId.toString(), bookingEventBev.getBevIntegratorOrder()));

                    if (cancelBooking != null) {
                        bookingEventBev.setBevStatus(Constants.BOOKING_STATUS.CANCELLED.codeToSave);
                        bookingeventBevRepository.saveAndFlush(bookingEventBev);
                    }
                } else if (bookingEventBev.getBevStatus().equals(Constants.BOOKING_STATUS.CONFIRMED.codeToSave)) {
                    bookingEventBev.setBevStatus(Constants.BOOKING_STATUS.CANCELLED.codeToSave);
                    bookingeventBevRepository.saveAndFlush(bookingEventBev);
                }
            });

        }

        bookingResponse = readBooking(bokRead.getCompanyuserCou().getId().getCouCompany(),
                bokRead.getCompanyuserCou().getId().getCouId(),
                bokRead.getId());

        if (bookingResponse == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Booking not found");

        if (!CollectionUtils.isEmpty(bookingResponse.events()) ||
                !CollectionUtils.isEmpty(bookingResponse.flights()) ||
                !CollectionUtils.isEmpty(bookingResponse.hotels())) {

            if (!CollectionUtils.isEmpty(bookingResponse.events())) {
                for (DefaultRecord.EventBooked bookingeventBev : bookingResponse.events()) {
                    if (!bookingeventBev.status().equals(Constants.BOOKING_STATUS.CANCELLED)) {
                        throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking event not cancelled correctly on " + bokRead.getBokReference() + " booking");
                    }
                }
            }

            if (!CollectionUtils.isEmpty(bookingResponse.flights())) {
                for (DefaultRecord.FlightBooked bookingflightBfl : bookingResponse.flights()) {
                    if (!bookingflightBfl.status().equals(Constants.BOOKING_STATUS.CANCELLED)) {
                        throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking Flight not cancelled correctly on " + bokRead.getBokReference() + " booking");
                    }
                }
            }

            if (!CollectionUtils.isEmpty(bookingResponse.hotels())) {
                for (DefaultRecord.HotelBooked bookinghotelBkh : bookingResponse.hotels()) {
                    if (!bookinghotelBkh.status().equals(Constants.BOOKING_STATUS.CANCELLED)) {
                        throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking Hotel not cancelled correctly on " + bokRead.getBokReference() + " booking");
                    }
                }
            }
            bokRead.setBokStatus(Constants.BOOKING_STATUS.CANCELLED.codeToSave);
            bookingBokRepository.saveAndFlush(bokRead);

            this.emailService.sendEmailCancelConfirmation(new DefaultRecord.EmailConfirmationBookingRequest(
                    bokRead.getCompanyuserCou().getId().getCouCompany(),
                    bokRead.getCompanyuserCou().getId().getCouId(),
                    bokRead.getId(),
                    new DefaultRecord.SendEmailConfig(
                            bokRead.getCompanyuserCou().getCouEmail(),
                            null,
                            "alex@chameleon.global,felipe.martins@chameleon.global"
                    )
            ));

        }

        bookingResponse = new DefaultRecord.BookingResponse(
                bookingResponse.id(),
                bookingResponse.reference(),
                Constants.BOOKING_STATUS.CANCELLED,
                bookingResponse.create(),
                bookingResponse.lastUpdate(),
                bookingResponse.bookedBy(),
                bookingResponse.obs(),
                null,
                bookingResponse.ip(),
                bookingResponse.events(),
                bookingResponse.flights(),
                bookingResponse.transfers(),
                bookingResponse.hotels(),
                bookingResponse.dailyTours(),
                bookingResponse.payments(),
                null,
                null
        );

        return bookingResponse;
    }

    private void cancelServiceHotelOnError(ChameleonHotelBookingService chameleonHotelBookingService, CancelService cancelService, DefaultRecord.BookingRequest bookingRequest) {
        if (cancelService.getBookinghotelBkh() != null) {
            chameleonHotelBookingService.supplierHubId = Constants.INTEGRATOR.CHAMELEONGLOBAL.code;
            chameleonHotelBookingService.companyId = bookingRequest.companyId().toString();

            chameleonHotelBookingService.cancelBookingHotel(cancelService.getBookinghotelBkh().getBkhIntegratorOrder());
        }
    }

    private void cancelDailyTourOnError(ChameleonDailyTourBookingService chameleonDailyTourBookingService, CancelService cancelService, DefaultRecord.BookingRequest bookingRequest) {
        if (!CollectionUtils.isEmpty(cancelService.getBookingdailytourBkd())) {
            chameleonDailyTourBookingService.supplierHubId = Constants.INTEGRATOR.CHAMELEONGLOBAL.code;
            chameleonDailyTourBookingService.companyId = bookingRequest.companyId().toString();

            cancelService.getBookingdailytourBkd().forEach(bookingDailyTour -> {
                chameleonDailyTourBookingService.cancelBookingDailyTour(bookingDailyTour.getBkdIntegratorOrder());
            });
        }
    }

    private void cancelTransferOnError(ChameleonTransferBookingService chameleonTransferBookingService, CancelService cancelService, DefaultRecord.BookingRequest bookingRequest) {

        if (!CollectionUtils.isEmpty(cancelService.getBookingtransferBkt())) {
            chameleonTransferBookingService.supplierHubId = Constants.INTEGRATOR.CHAMELEONGLOBAL.code;
            chameleonTransferBookingService.companyId = bookingRequest.companyId().toString();

            cancelService.getBookingtransferBkt().forEach(bookingTransfer -> {
                chameleonTransferBookingService.cancelBookingTransfer(bookingTransfer.getBktIntegratorOrder());
            });
        }
    }

    private void cancelFlightOnError(DowntownBookingService downtownBookingService, CancelService cancelService, DefaultRecord.BookingRequest bookingRequest) {

        if (cancelService.getBookingflightBfl() != null) {
            downtownBookingService.supplierHubId = Constants.INTEGRATOR.DOWNTOWNTRAVEL.code;
            downtownBookingService.companyId = bookingRequest.toString();

            this.downtownBookingService.cancelBookingFlight(new DefaultRecord.CancelBookingRequest(bookingRequest.companyId().toString(), cancelService.getBookingflightBfl().getBflIntegratorOrder()));

        }
    }

    private void cancelAll(ChameleonHotelBookingService chameleonHotelBookingService,
                           ChameleonDailyTourBookingService chameleonDailyTourBookingService,
                           ChameleonTransferBookingService chameleonTransferBookingService,
                           DowntownBookingService downtownBookingService, CancelService cancelService, DefaultRecord.BookingRequest bookingRequest) {

        cancelServiceHotelOnError(chameleonHotelBookingService, cancelService, bookingRequest);

        cancelDailyTourOnError(chameleonDailyTourBookingService, cancelService, bookingRequest);

        cancelTransferOnError(chameleonTransferBookingService, cancelService, bookingRequest);

        cancelFlightOnError(downtownBookingService, cancelService, bookingRequest);
    }

    public DefaultRecord.Review addBookingReview(UUID companyID, UUID userId, UUID bookingID, DefaultRecord.Review review) {
        if (readBooking(companyID, userId, bookingID) == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Booking not found");

        return libraryConverterCommons.convertToReview(
                bookingreviewBkrRepository.saveAndFlush(
                        BookingreviewBkr.builder()
                                .id(BookingreviewBkrId.builder()
                                        .bkrBookingid(bookingID)
                                        .bkrSequence(bookingreviewBkrRepository.getNextSequence(bookingID).add(BigInteger.ONE).intValue())
                                        .build())
                                .bkrDate(LocalDateTime.now())
                                .bkrReview(review.review())
                                .bkrStar(review.star().shortValue())
                                .bkrHomolog(false)
                                .bkrDatehomolog(null)
                                .bkrBookingid(new BookingBok(bookingID))
                                .build()));
    }

    public DefaultRecord.Review homologBookingReview(UUID companyID, UUID userId, UUID bookingID, int reviewSequence, boolean homolog) {
        if (readBooking(companyID, userId, bookingID) == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Booking not found");

        BookingreviewBkr bookingreviewBkr = bookingreviewBkrRepository.findBookingreviewBkr(bookingID, reviewSequence);
        if (bookingreviewBkr == null)
            throw new ChameleonException(HttpStatus.NOT_FOUND, "Review not found");

        bookingreviewBkr.setBkrHomolog(homolog);
        bookingreviewBkr.setBkrDatehomolog(LocalDateTime.now());

        bookingreviewBkr = bookingreviewBkrRepository.saveAndFlush(bookingreviewBkr);

        //Rebuild the wl-infor
        callReloadWhiteLabel(companyID);

        return libraryConverterCommons.convertToReview(bookingreviewBkr);
    }

    private void callReloadWhiteLabel(UUID companyID) {
        if (this.token == null)
            this.token = returnKeyCloakToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", this.token);

        String reloadResponse = restTemplate.exchange(
                this.whiteLabelURL + "/reload-wl-info?company-id=" + companyID,
                HttpMethod.PUT,
                new HttpEntity<>(headers),
                String.class
        ).getBody();

        log.info("Reload White Label response: {}", reloadResponse);
    }

    public List<DefaultRecord.ReviewList> searchBookingReview(UUID companyID, UUID userId) {
        List<BookingreviewBkr> bookingreviewBkrs = bookingreviewBkrRepository.findAllBookingreviewBkr(companyID);

        if (!CollectionUtils.isEmpty(bookingreviewBkrs))
            return new ArrayList<>(bookingreviewBkrs.stream().map(libraryConverterCommons::convertToReviewList).toList());

        return Collections.emptyList();
    }
}

