package com.chameleonglobal.chameleonsetbooking.service;

import com.chameleonglobal.chameleonsetbooking.domain.dto.Constants;
import com.chameleonglobal.chameleonsetbooking.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.*;
import com.chameleonglobal.chameleonsetbooking.domain.model.*;
import com.chameleonglobal.chameleonsetbooking.domain.redis.CalculatedPrice;
import com.chameleonglobal.chameleonsetbooking.domain.redis.Event;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyComRepository;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyintegratorCinRepository;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyuserCouRepository;
import com.chameleonglobal.chameleonsetbooking.repository.SupplierdeliverySudRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@Service
public class TravelConnectionBookingService extends MainBookingServiceIntegration {
    @Value("${spring.key.travel-connection}")
    private String travelConnection = "http://chameleonset-int-travelconnection/travel-connection/v1";

    final SupplierdeliverySudRepository supplierdeliverySudRepository ;

    private final RestTemplate restTemplate;

    protected TravelConnectionBookingService(CompanyintegratorCinRepository companyintegratorCinRepository, CompanyComRepository companyComRepository,
                                             CompanyuserCouRepository companyuserCouRepository,
                                             WebClient.Builder webClientBuilder, SupplierdeliverySudRepository supplierdeliverySudRepository, RestTemplate restTemplate) {
        super(companyintegratorCinRepository, companyComRepository, companyuserCouRepository,
                webClientBuilder);
        this.supplierdeliverySudRepository = supplierdeliverySudRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public DefaultRecord.OrderBooking createRequest(String comments, DefaultRecord.EventBooking eventBooking,
                                                    Event eventRedis) {
        SupplierdeliverySud supplierdeliverySud = supplierdeliverySudRepository.findById(eventBooking.deliveryId());

        List<DefaultRecord.GuestIntegrations> guests = new ArrayList<>();
        eventBooking.guests().forEach(guest -> {
            guests.add(new DefaultRecord.GuestIntegrations(
                    guest.firstName(),
                    guest.lastName(),
                    null,
                    null,
                    StringUtils.hasText(guest.phone()) ? guest.phone() : null,
                    StringUtils.hasText(guest.email()) ? guest.email() : null
            ));
        });

        List<DefaultRecord.ProductBookingRequest> productBookingRequests = new ArrayList<>();
        productBookingRequests.add(new DefaultRecord.ProductBookingRequest(
                Long.parseLong(eventRedis.getIntegrator().getProductId()),
                Long.parseLong(eventBooking.ticketId()),
                eventBooking.quantity(),
                Long.parseLong(supplierdeliverySud.getSudSupplierid()),
                guests
        ));

        return new DefaultRecord.OrderBooking(
                new DefaultRecord.OrderBookingRequest(
                        productBookingRequests,
                        comments
                )
        );
    }

    @Override
    public BookingeventBev makeBookingEvent(String comments, DefaultRecord.EventBooking eventBooking,
                                            Event eventRedis, CalculatedPrice calculatedPrice) {
        BookingeventBev bookingeventBev = null;

        returnKeyCloakToken();

        DefaultRecord.OrderBooking orderBooking = createRequest(comments, eventBooking, eventRedis);

        CompanyintegratorCin cinIntegrator = this.companyintegratorCinRepository.findByComId(UUID.fromString(eventRedis.getIntegrator().getCompanyId()),
                eventRedis.getIntegrator().getName());

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Authorization", this.token);

        DefaultRecord.OrderBookingResponse orderResponse = restTemplate.exchange(
                travelConnection + "/orders?company-id=" + eventRedis.getIntegrator().getCompanyId(),
                HttpMethod.POST,
                new HttpEntity<>(orderBooking, headers),
                DefaultRecord.OrderBookingResponse.class
        ).getBody();

        if (orderResponse != null) {
            DefaultRecord.Order readOrder = restTemplate.exchange(
                    travelConnection + "/orders/" + orderResponse.order().order_no() + "?company-id=" + eventRedis.getIntegrator().getCompanyId(),
                    HttpMethod.GET,
                    new HttpEntity<>(headers),
                    DefaultRecord.Order.class
            ).getBody();

            if (readOrder != null) {
                DefaultRecord.ProductOrder productOrder = readOrder.invoice().products().getFirst();

                //Make the booking
                bookingeventBev = new BookingeventBev(new BookingeventBevId(null, UUID.randomUUID()));
                bookingeventBev.setBevSequence(0);
                bookingeventBev.setBevEvent(new EventEve(eventBooking.id()));
                bookingeventBev.setBevCreate(LocalDate.now());
                bookingeventBev.setBevIntegrator(new CompanyintegratorCin(cinIntegrator.getId()));
                bookingeventBev.setBevIntegratorOrder(readOrder.order_num());
                bookingeventBev.setBevQuantity(productOrder.qty());
                bookingeventBev.setBevStatus(Constants.BOOKING_STATUS.CONFIRMED.codeToSave);
                if (productOrder.ticket_option() != null) {
                    bookingeventBev.setBevTicketId(String.valueOf(productOrder.ticket_option().id()));
                    bookingeventBev.setBevTicketName(productOrder.ticket_option().name());

                    if (productOrder.ticket_option().delivery_method() != null) {
                        bookingeventBev.setBevDeliveryId(String.valueOf(productOrder.ticket_option().delivery_method().id()));
                        bookingeventBev.setBevDeliveryName(productOrder.ticket_option().delivery_method().name());
                    }
                }
                bookingeventBev.setBevCurrency(calculatedPrice.getSales().getCurrency());
                bookingeventBev.setBevAmount(calculatedPrice.getSales().getAmount() * productOrder.qty());
                bookingeventBev.setBevComment(!CollectionUtils.isEmpty(readOrder.notes()) ? readOrder.notes().getFirst() : null);

                createBookingEventPrice(calculatedPrice, bookingeventBev);
            }
        }

        return bookingeventBev;
    }

    private void createBookingEventPrice(CalculatedPrice calculatedPrice, BookingeventBev bookingeventBev) {
        if (bookingeventBev.getBookingeventpriceBeps() != null)
            bookingeventBev.setBookingeventpriceBeps(new HashSet<>());

        loadAllComposition(calculatedPrice);

        //We need to add all calculated price inside the system;
        //Integrator -> Company
        BookingeventpriceBep bepIntegratorToCompany = createBookingeventpriceBep(bookingeventBev.getId().getBevId(), 0);
        bepIntegratorToCompany.setBepIntegratorfrom(bookingeventBev.getBevIntegrator());
        bepIntegratorToCompany.setCompanyComTo(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bepIntegratorToCompany.setBepCurrencynet(calculatedPrice.getNet().getCurrency());
        bepIntegratorToCompany.setBepNet(calculatedPrice.getNet().getAmount() * bookingeventBev.getBevQuantity());
        if (calculatedPrice.getRate() > 0.0)
            bepIntegratorToCompany.setBepRate(calculatedPrice.getRate());
        bepIntegratorToCompany.setBepCurrencysales(calculatedPrice.getSales().getCurrency());
        bepIntegratorToCompany.setBepSales(bepIntegratorToCompany.getBepNet() * bepIntegratorToCompany.getBepRate());
        bookingeventBev.getBookingeventpriceBeps().add(bepIntegratorToCompany);

        //Company -> Company
        BookingeventpriceBep bepCompanyToCompany = createBookingeventpriceBep(bookingeventBev.getId().getBevId(), 1);
        bepCompanyToCompany.setCompanyComFrom(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bepCompanyToCompany.setCompanyComTo(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bepCompanyToCompany.setBepCurrencynet(calculatedPrice.getSales().getCurrency());
        bepCompanyToCompany.setBepNet(bepIntegratorToCompany.getBepSales());
        if (compCompanyMarkup != null) {
            bepCompanyToCompany.setBepMkpType(compCompanyMarkup.getPercent_or_amount());
            bepCompanyToCompany.setBepMkpValue(compCompanyMarkup.getConfig_value());
            bepCompanyToCompany.setBepMkpCalculated(compCompanyMarkup.getAmount() * bookingeventBev.getBevQuantity());
        }
        if (compCompanyCommission != null) {
            bepCompanyToCompany.setBepCommType(compCompanyCommission.getPercent_or_amount());
            bepCompanyToCompany.setBepCommValue(compCompanyCommission.getConfig_value());
            bepCompanyToCompany.setBepCommCalculated(compCompanyCommission.getAmount() * bookingeventBev.getBevQuantity());
        }
        bepCompanyToCompany.setBepCurrencysales(bepIntegratorToCompany.getBepCurrencysales());
        bepCompanyToCompany.setBepSales(bepCompanyToCompany.getBepNet() + bepCompanyToCompany.getBepMkpCalculated() + bepCompanyToCompany.getBepCommCalculated());
        bookingeventBev.getBookingeventpriceBeps().add(bepCompanyToCompany);

        //Company -> User Logged
        BookingeventpriceBep bepCompanyToCompanyUser = createBookingeventpriceBep(bookingeventBev.getId().getBevId(), 2);
        bepCompanyToCompanyUser.setCompanyComFrom(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bepCompanyToCompanyUser.setCompanyuserCouTo(new CompanyuserCou(new CompanyuserCouId(UUID.fromString(this.companyId), 0, UUID.fromString(this.userId))));
        bepCompanyToCompanyUser.setBepCurrencynet(bepCompanyToCompany.getBepCurrencysales());
        bepCompanyToCompanyUser.setBepNet(bepCompanyToCompany.getBepSales());
        if (compCommissionUser != null) {
            bepCompanyToCompanyUser.setBepCommType(compCommissionUser.getPercent_or_amount());
            bepCompanyToCompanyUser.setBepCommValue(compCommissionUser.getConfig_value());
            bepCompanyToCompanyUser.setBepCommCalculated(compCommissionUser.getAmount() * bookingeventBev.getBevQuantity());
        }
        bepCompanyToCompanyUser.setBepCurrencysales(bepCompanyToCompany.getBepCurrencysales());
        bepCompanyToCompanyUser.setBepSales(bepCompanyToCompanyUser.getBepNet() + bepCompanyToCompanyUser.getBepCommCalculated());
        bookingeventBev.getBookingeventpriceBeps().add(bepCompanyToCompanyUser);
    }

    private BookingeventpriceBep createBookingeventpriceBep(UUID bepEvent, Integer bepSequence) {
        BookingeventpriceBep bookingeventpriceBep = new BookingeventpriceBep(new BookingeventpriceBepId(null, bepEvent, bepSequence));
        bookingeventpriceBep.setBepRate(1.0);
        bookingeventpriceBep.setBepMkpType(Constants.MARKUP_TYPE.PERCENT.code);
        bookingeventpriceBep.setBepMkpValue(0.0);
        bookingeventpriceBep.setBepMkpCalculated(0.0);
        bookingeventpriceBep.setBepCommType(Constants.MARKUP_TYPE.PERCENT.code);
        bookingeventpriceBep.setBepCommValue(0.0);
        bookingeventpriceBep.setBepCommCalculated(0.0);

        return bookingeventpriceBep;
    }

    @Override
    public BookingflightBfl makeBookingFlight(UUID companyId, String comments, DefaultRecord.FlightBookingSetRequest flightBookingSetRequest, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public BookinghotelBkh makeBookingHotel(UUID companyId, String comments, Hotel hotel, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public List<BookingtransferBkt> makeBookingTransfer(UUID companyId, String comments, TransferItemAvail transferItemAvail, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public List<BookingdailytourBkd> makeBookingDailyTour(UUID companyId, String comments, DailyTour dailyTour, CalculatedPrice calculatedPrice) throws Exception {
        return List.of();
    }

    @Override
    public CancelBookingRS cancelBookingHotel(String hotelId) {
        return null;
    }

    @Override
    public CancelBookingRS cancelBookingTransfer(String hotelId) {
        return null;
    }

    @Override
    public CancelBookingRS cancelBookingDailyTour(String hotelId) {
        return null;
    }

    @Override
    public DefaultRecord.CancelBooking cancelBookingEvent(DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        return null;
    }

    @Override
    public DefaultRecord.CancelBooking cancelBookingFlight(DefaultRecord.CancelBookingRequest cancelBookingRequest) {
        return null;
    }
}
