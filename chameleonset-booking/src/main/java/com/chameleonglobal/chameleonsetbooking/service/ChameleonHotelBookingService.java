package com.chameleonglobal.chameleonsetbooking.service;

import com.chameleonglobal.chameleonsetbooking.domain.dto.Constants;
import com.chameleonglobal.chameleonsetbooking.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.*;
import com.chameleonglobal.chameleonsetbooking.domain.dto.servicebooking.SoapEnvelope;
import com.chameleonglobal.chameleonsetbooking.domain.model.*;
import com.chameleonglobal.chameleonsetbooking.domain.redis.CalculatedPrice;
import com.chameleonglobal.chameleonsetbooking.domain.redis.Event;
import com.chameleonglobal.chameleonsetbooking.exception.ChameleonException;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyComRepository;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyintegratorCinRepository;
import com.chameleonglobal.chameleonsetbooking.repository.CompanyuserCouRepository;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.io.StringReader;
import java.io.StringWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

@Slf4j
@Service
public class ChameleonHotelBookingService extends MainBookingServiceIntegration {


    protected ChameleonHotelBookingService(CompanyintegratorCinRepository companyintegratorCinRepository,
                                           CompanyComRepository companyComRepository,
                                           CompanyuserCouRepository companyuserCouRepository,
                                           WebClient.Builder webClientBuilder) {
        super(companyintegratorCinRepository, companyComRepository, companyuserCouRepository, webClientBuilder);
    }

    @Override
    public DefaultRecord.OrderBooking createRequest(String comments, DefaultRecord.EventBooking eventBooking, Event eventRedis) {
        return null;
    }

    @Override
    public BookingeventBev makeBookingEvent(String comments, DefaultRecord.EventBooking eventBooking, Event eventRedis, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public BookingflightBfl makeBookingFlight(UUID companyId, String comments,
                                              DefaultRecord.FlightBookingSetRequest flightBookingSetRequest,
                                              CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public List<BookingtransferBkt> makeBookingTransfer(UUID companyId, String comments, TransferItemAvail transferItemAvail, CalculatedPrice calculatedPrice) {
        return null;
    }

    @Override
    public List<BookingdailytourBkd> makeBookingDailyTour(UUID companyId, String comments, DailyTour dailyTour, CalculatedPrice calculatedPrice) throws Exception {
        return null;
    }

    @Override
    public BookinghotelBkh makeBookingHotel(UUID companyId, String comments, Hotel hotel, CalculatedPrice calculatedPrice) {
        try {
            loadAllConfig();

            String chameleonBookingRequest = buildSoapBookingRQ(hotel);

            return bookingHotel(chameleonBookingRequest, calculatedPrice);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public CancelBookingRS cancelBookingHotel(String hotelId) {
        try {
            loadAllConfig();

            String chameleonBookingRequest = buildSoapCancelHotelBookingRQ(hotelId);

            return cancelHotel(chameleonBookingRequest);
        } catch (Exception e) {
            throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR, "Booking Not cancelled");
        }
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

    private BookinghotelBkh createBookingHotelBkh(String chameleonBookingRequest, String chameleonBookingResponse,
                                                  BookingRS bookingHotelRS, CalculatedPrice calculatedPrice) {
        if (bookingHotelRS != null
                && bookingHotelRS.getBookings() != null
                && bookingHotelRS.getBookings().getBooking() != null
                && !bookingHotelRS.getBookings().getBooking().isEmpty()
                && bookingHotelRS.getBookings().getBooking().getFirst().getBookingHotels() != null
                && bookingHotelRS.getBookings().getBooking().getFirst().getBookingHotels().getBookingHotel() != null
                && !bookingHotelRS.getBookings().getBooking().getFirst().getBookingHotels().getBookingHotel().isEmpty()) {

            BookinghotelBkh bookingHotelBkh = new BookinghotelBkh(
                    new BookinghotelBkhId(
                            UUID.randomUUID(),
                            null
                    )
            );

            Booking bookingRs = bookingHotelRS.getBookings().getBooking().getFirst();

            BookingHotel firstBookingHotel = bookingRs.getBookingHotels().getBookingHotel().getFirst();

            String bkhIntegratorOrder = bookingRs.getBookingId() != null ? bookingRs.getBookingId().toString() : "--";

            String bkhCode = firstBookingHotel.getHotelCode() != null ? firstBookingHotel.getHotelCode() : "--";

            String bkhName = firstBookingHotel.getHotelName() != null ? firstBookingHotel.getHotelName() : "--";

            LocalDate bkhCheckin = firstBookingHotel.getDateFrom() != null
                    ? firstBookingHotel.getDateFrom().toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
                    : LocalDate.MIN;
            LocalDate bkhCheckout = firstBookingHotel.getDateTo() != null
                    ? firstBookingHotel.getDateTo().toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
                    : LocalDate.MIN;

            String bkhMealplan = firstBookingHotel.getMealPlan() != null ? firstBookingHotel.getMealPlan() : "--";

            String bkhCategory = firstBookingHotel.getHotelCategory() != null ? firstBookingHotel.getHotelCategory() : "--";

            String bkhDestination = firstBookingHotel.getDestination() != null ? firstBookingHotel.getDestination() : "--";

            String bkhAddress = firstBookingHotel.getAddress() != null && firstBookingHotel.getAddress().getAddress() != null
                    ? firstBookingHotel.getAddress().getAddress()
                    : "--";
            String bkhComment = firstBookingHotel.getSpecialRequest() != null ? firstBookingHotel.getSpecialRequest() : "--";

            String bkhCurrency = bookingRs.getCurrency() != null && bookingRs.getCurrency().getCode() != null
                    ? bookingRs.getCurrency().getCode()
                    : "--";

            double bkhAmount = firstBookingHotel.getBookingHotelRooms() != null
                    && firstBookingHotel.getBookingHotelRooms().getBookingHotelRooms() != null
                    && !firstBookingHotel.getBookingHotelRooms().getBookingHotelRooms().isEmpty()
                    && firstBookingHotel.getBookingHotelRooms().getBookingHotelRooms().getFirst().getTotalSalePrice() != null
                    ? firstBookingHotel.getBookingHotelRooms().getBookingHotelRooms().getFirst().getTotalSalePrice().doubleValue()
                    : 0.0;

            bookingHotelBkh.setBkhBooking(new BookingBok());
            bookingHotelBkh.setBkhSequence(0);
            bookingHotelBkh.setBkhCreate(LocalDate.now());
            bookingHotelBkh.setBkhIntegrator(companyintegratorCin);
            bookingHotelBkh.setBkhIntegratorOrder(bkhIntegratorOrder);
            bookingHotelBkh.setBkhCode(bkhCode);
            bookingHotelBkh.setBkhName(bkhName);
            bookingHotelBkh.setBkhCheckin(bkhCheckin);
            bookingHotelBkh.setBkhCheckout(bkhCheckout);
            bookingHotelBkh.setBkhMealplan(bkhMealplan);
            bookingHotelBkh.setBkhCategory(bkhCategory);
            bookingHotelBkh.setBkhDestination(bkhDestination);
            bookingHotelBkh.setBkhAddress(bkhAddress);
            bookingHotelBkh.setBkhComment(bkhComment);
            bookingHotelBkh.setBkhCurrency(bkhCurrency);
            bookingHotelBkh.setBkhAmount(bkhAmount);
            bookingHotelBkh.setBkhRequestapi(chameleonBookingRequest);
            bookingHotelBkh.setBkhResponseapi(chameleonBookingResponse);
            bookingHotelBkh.setBkhStatus(bookingRs.getStatus() != null ? bookingRs.getStatus().getCode() : "--");

            buildBookingHotelRoom(bookingHotelBkh, bookingRs);

            createBookingHotelPrice(calculatedPrice, bookingHotelBkh);

            return bookingHotelBkh;
        }
        return null;
    }

    private void createBookingHotelPrice(CalculatedPrice calculatedPrice, BookinghotelBkh bookinghotelBkh) {
        if (bookinghotelBkh.getBookinghotelpriceBhps() != null)
            bookinghotelBkh.setBookinghotelpriceBhps(new HashSet<>());

        loadAllComposition(calculatedPrice);

        //We need to add all calculated price inside the system;
        //Integrator -> Company
        BookinghotelpriceBhp bhpIntegratorToCompany = createBookinghotelpriceBhp(bookinghotelBkh.getId().getBkhId(), 0);
        bhpIntegratorToCompany.setBhpIntegratorfrom(bookinghotelBkh.getBkhIntegrator());
        bhpIntegratorToCompany.setCompanyComTo(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bhpIntegratorToCompany.setBhpCurrencyNet(calculatedPrice.getNet().getCurrency());
        bhpIntegratorToCompany.setBhpNet(calculatedPrice.getNet().getAmount());
        if (calculatedPrice.getRate() > 0.0)
            bhpIntegratorToCompany.setBhpRate(calculatedPrice.getRate());
        bhpIntegratorToCompany.setBhpCurrencysales(calculatedPrice.getSales().getCurrency());
        bhpIntegratorToCompany.setBhpSales(bhpIntegratorToCompany.getBhpNet() * bhpIntegratorToCompany.getBhpRate());
        bookinghotelBkh.getBookinghotelpriceBhps().add(bhpIntegratorToCompany);

        //Company -> Company
        BookinghotelpriceBhp bhpCompanyToCompany = createBookinghotelpriceBhp(bookinghotelBkh.getId().getBkhId(), 1);
        bhpCompanyToCompany.setCompanyComFrom(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bhpCompanyToCompany.setCompanyComTo(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bhpCompanyToCompany.setBhpCurrencyNet(calculatedPrice.getSales().getCurrency());
        bhpCompanyToCompany.setBhpNet(bhpIntegratorToCompany.getBhpSales());
        if (compCompanyMarkup != null) {
            bhpCompanyToCompany.setBhpMkpType(compCompanyMarkup.getPercent_or_amount());
            bhpCompanyToCompany.setBhpMkpValue(compCompanyMarkup.getConfig_value());
            bhpCompanyToCompany.setBhpMkpCalculated(compCompanyMarkup.getAmount());
        }
        if (compCompanyCommission != null) {
            bhpCompanyToCompany.setBhpCommType(compCompanyCommission.getPercent_or_amount());
            bhpCompanyToCompany.setBhpCommValue(compCompanyCommission.getConfig_value());
            bhpCompanyToCompany.setBhpCommCalculated(compCompanyCommission.getAmount());
        }
        bhpCompanyToCompany.setBhpCurrencysales(bhpIntegratorToCompany.getBhpCurrencysales());
        bhpCompanyToCompany.setBhpSales(bhpCompanyToCompany.getBhpNet() + bhpCompanyToCompany.getBhpMkpCalculated() + bhpCompanyToCompany.getBhpCommCalculated());
        bookinghotelBkh.getBookinghotelpriceBhps().add(bhpCompanyToCompany);

        //Company -> User Logged
        BookinghotelpriceBhp bhpCompanyToCompanyUser = createBookinghotelpriceBhp(bookinghotelBkh.getId().getBkhId(), 2);
        bhpCompanyToCompanyUser.setCompanyComFrom(new CompanyCom(new CompanyComId(UUID.fromString(this.companyId), 0)));
        bhpCompanyToCompanyUser.setCompanyuserCouTo(new CompanyuserCou(new CompanyuserCouId(UUID.fromString(this.companyId), 0, UUID.fromString(this.userId))));
        bhpCompanyToCompanyUser.setBhpCurrencyNet(bhpCompanyToCompany.getBhpCurrencysales());
        bhpCompanyToCompanyUser.setBhpNet(bhpCompanyToCompany.getBhpSales());
        if (compCommissionUser != null) {
            bhpCompanyToCompanyUser.setBhpCommType(compCommissionUser.getPercent_or_amount());
            bhpCompanyToCompanyUser.setBhpCommValue(compCommissionUser.getConfig_value());
            bhpCompanyToCompanyUser.setBhpCommCalculated(compCommissionUser.getAmount());
        }
        bhpCompanyToCompanyUser.setBhpCurrencysales(bhpCompanyToCompany.getBhpCurrencysales());
        bhpCompanyToCompanyUser.setBhpSales(bhpCompanyToCompanyUser.getBhpNet() + bhpCompanyToCompanyUser.getBhpCommCalculated());
        bookinghotelBkh.getBookinghotelpriceBhps().add(bhpCompanyToCompanyUser);
    }

    private BookinghotelpriceBhp createBookinghotelpriceBhp(UUID bhpHotel, Integer bhpSequence) {
        BookinghotelpriceBhp bookinghotelpriceBhp = new BookinghotelpriceBhp(new BookinghotelpriceBhpId(null, bhpHotel, bhpSequence));
        bookinghotelpriceBhp.setBhpRate(1.0);
        bookinghotelpriceBhp.setBhpMkpType(Constants.MARKUP_TYPE.PERCENT.code);
        bookinghotelpriceBhp.setBhpMkpValue(0.0);
        bookinghotelpriceBhp.setBhpMkpCalculated(0.0);
        bookinghotelpriceBhp.setBhpCommType(Constants.MARKUP_TYPE.PERCENT.code);
        bookinghotelpriceBhp.setBhpCommValue(0.0);
        bookinghotelpriceBhp.setBhpCommCalculated(0.0);

        return bookinghotelpriceBhp;
    }

    private void buildBookingHotelRoom(BookinghotelBkh bookingHotelBkh, Booking booking) {
        BookingHotel bookingHotel = booking.getBookingHotels().getBookingHotel().getFirst();

        if (bookingHotel.getBookingHotelRooms() != null &&
                bookingHotel.getBookingHotelRooms().getBookingHotelRooms() != null &&
                !bookingHotel.getBookingHotelRooms().getBookingHotelRooms().isEmpty()) {

            bookingHotelBkh.setBookinghotelroomBhrs(new HashSet<>());

            bookingHotel.getBookingHotelRooms().getBookingHotelRooms().forEach(bkhRoom -> {
                BookinghotelroomBhr bookinghotelroomBhr = new BookinghotelroomBhr(
                        new BookinghotelroomBhrId(
                                null,
                                bookingHotelBkh.getId().getBkhId(),
                                bookingHotelBkh.getBookinghotelroomBhrs().size()
                        )
                );

                bookinghotelroomBhr.setBhrCode(bkhRoom.getRoomCode() != null ? bkhRoom.getRoomCode() : "--");
                bookinghotelroomBhr.setBhrDescription(bkhRoom.getRoomDescription() != null ? bkhRoom.getRoomDescription() : "--");
                bookinghotelroomBhr.setBhrBoard(bkhRoom.getBoardCode() != null ? bkhRoom.getBoardCode() : "--");
                bookinghotelroomBhr.setBhrBoardname(bkhRoom.getBoardDescription() != null ? bkhRoom.getBoardDescription() : "--");
                bookinghotelroomBhr.setBhrCurrency(booking.getCurrency() != null && booking.getCurrency().getCode() != null
                        ? booking.getCurrency().getCode()
                        : "--");
                bookinghotelroomBhr.setBhrAmount(bkhRoom.getTotalSalePrice() != null ? bkhRoom.getTotalSalePrice().doubleValue() : 0.0);

                if (booking.getGuest() != null && !CollectionUtils.isEmpty(booking.getGuest().getGuest()))
                    bookinghotelroomBhr.setBookinghotelroomguestBrgs(
                            buildHotelRoomGuest(bookinghotelroomBhr, booking.getGuest().getGuest())
                    );

                bookingHotelBkh.getBookinghotelroomBhrs().add(bookinghotelroomBhr);
            });
        }

    }

    private Set<BookinghotelroomguestBrg> buildHotelRoomGuest(BookinghotelroomBhr bookinghotelroomBhr, List<Guest> guest) {
        Set<BookinghotelroomguestBrg> bookinghotelroomguestBrgs = new HashSet<>();
        AtomicInteger bookinghotelroomguestBrgCounter = new AtomicInteger(0);

        guest.forEach(guestBrg -> {
            BookinghotelroomguestBrg bookinghotelroomguestBrg = new BookinghotelroomguestBrg(
                    new BookinghotelroomguestBrgId(
                            null,
                            bookinghotelroomBhr.getId().getBhrHotel(),
                            bookinghotelroomBhr.getId().getBhrId(),
                            bookinghotelroomguestBrgCounter.get()
                    )
            );

            bookinghotelroomguestBrg.setBrgPhone(guestBrg.getPhone() != null ? guestBrg.getPhone() : "--");
            bookinghotelroomguestBrg.setBrgFirstname(guestBrg.getFirstName() != null ? guestBrg.getFirstName() : "--");
            bookinghotelroomguestBrg.setBrgLastname(guestBrg.getLastName() != null ? guestBrg.getLastName() : "--");
            bookinghotelroomguestBrg.setBrgEmail(guestBrg.getEmail() != null ? guestBrg.getEmail() : "--");

            bookinghotelroomguestBrgs.add(bookinghotelroomguestBrg);

            bookinghotelroomguestBrgCounter.getAndIncrement();
        });

        return bookinghotelroomguestBrgs;
    }

    private void insertPriceOnHotel(Hotel hotel, Price priceBook) {
        hotel.getAvailableRooms().getAvailableRoom().forEach(availableRoom -> {
            availableRoom.getRoom().forEach(room -> {
                room.setPrice(priceBook);
            });
        });
    }

    private String buildSoapBookingRQ(Hotel hotel) {
        String soapRQ = null;
        try {
            LocalDateTime now = LocalDateTime.now();

            String dateFrom = hotel.getDateFrom().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS"));

            String dateTo = hotel.getDateFrom().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS"));

            String formattedDate = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS"));

            //Create the hotel request XML
            hotel.setCode(hotel.getAvailableRooms().getAvailableRoom().getFirst().getCode());

            Constants.INTEGRATION_SUPPLIER integrationSupplier = Arrays.stream(Constants.INTEGRATION_SUPPLIER.values())
                    .filter(e -> e.hubID2.equals(hotel.getAvailableRooms().getAvailableRoom().getFirst().getSubSupplier()))
                    .findFirst()
                    .orElse(null);
            if (integrationSupplier != null)
                hotel.setSupplier(integrationSupplier.hubID);

            String hotelSoap = createHotelRQ(hotel);

            soapRQ = String.format("<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:web=\"http://webservice.chameleonws.com/\" xmlns:ns=\"http://www.opentravel.org/OTA/2003/05\">\n" +
                            "    <soapenv:Header/>\n" +
                            "    <soapenv:Body>\n" +
                            "        <web:ServiceBooking>\n" +
                            "            <BookingRQ BookingUUID=\"%s\">\n" +
                            "                <SupplierID>CTS</SupplierID>\n" +
                            "                <Login User=\"%s\" Password=\"%s\" PasswordEncrypted=\"true\" CmsUser=\"true\"/>\n" +
                            "                <Currency>%s</Currency>\n" +
                            "                <Language code=\"en_US\"/>\n" +
                            "                <IsRecursiveProcess>false</IsRecursiveProcess>\n" +
                            "                <Enable>false</Enable>\n" +
                            "                <DateFrom>%s</DateFrom>\n" +
                            "                <DateTo>%s</DateTo>\n" +
                            "                <Hotels>\n" +
                            "%s" +
                            "                </Hotels>\n" +
                            "                <RequestDate>%s</RequestDate>\n" +
                            "                <SearchAllDispatch>false</SearchAllDispatch>\n" +
                            "                <SearchResourceOnProducts>false</SearchResourceOnProducts>\n" +
                            "            </BookingRQ>\n" +
                            "        </web:ServiceBooking>\n" +
                            "    </soapenv:Body>\n" +
                            "</soapenv:Envelope>",
                    UUID.randomUUID().toString(),
                    this.chameleonConnectionParameters.username(),
                    this.chameleonConnectionParameters.password(),
                    this.companyintegratorCin.getCompanyCom().getComSalesCurrency(),
                    dateFrom,
                    dateTo,
                    hotelSoap,
                    formattedDate);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return soapRQ;
    }

    private String buildHotel(Hotel hotel) {
        String hotelRQ = null;
        String.format("<Hotels>\n" +
                "%s\n" +
                "</Hotels>\n");

        return hotelRQ;
    }

    private String buildHotelsRQ(Hotel hotel) {
        String city = buildCity(hotel.getAddress());
        String category = buildHotelCategory(hotel.getHotelCategory());
        String accomodationType = buildAccomodationType(hotel.getAccommodationType());
        String availableRoom = buildAvailableRoom(hotel.getAvailableRooms().getAvailableRoom());
        return String.format("<Hotel Token=\"%s\" Code=\"%s\" APIIntegration=\"true\">\n" +
                        "        <Name>%s</Name>\n" +
                        "        <Address>\n" +
                        "            %s\n" +
                        "        </Address>\n" +
                        "        <ChameleonSelect>%s</ChameleonSelect>\n" +
                        "        <ChmlnType>%s</ChmlnType>\n" +
                        "        <DestinationID>%s</DestinationID>\n" +
                        "        <Destination>%s</Destination>\n" +
                        "        <Rating>%s</Rating>\n" +
                        "%s\n" +
                        "%s" +
                        "        <DateFrom>%s</DateFrom>\n" +
                        "        <DateTo>%s</DateTo>\n" +
                        "        <MaxAgeINF>%s</MaxAgeINF>\n" +
                        "        <MaxAgeCHD>%s</MaxAgeCHD>\n" +
                        "        <AvailableRooms>\n" +
                        "%s\n" +
                        "        </AvailableRooms>\n" +
                        "        <HotelImages/>\n" +
                        "    </Hotel>\n",
                hotel.getToken(),
                hotel.getToken(),
                hotel.getName(),
                city,
                hotel.isChameleonSelect(),
                hotel.getChmlnType(),
                hotel.getDestinationID(),
                hotel.getDestination(),
                hotel.getRating(),
                category,
                accomodationType,
                hotel.getDateFrom(),
                hotel.getDateTo(),
                hotel.getMaxAgeINF(),
                hotel.getMaxAgeCHD(),
                availableRoom);
    }

    private String buildAvailableRoom(List<AvailableRoom> availableRooms) {
        StringBuilder availableRoomRQ = new StringBuilder();

        availableRooms.forEach(availableRoom -> {

            String rooms = buildRoom(availableRoom.getRoom());
            availableRoomRQ.append(String.format("<AvailableRoom TotalAvailRoom=\"%s\" Supplier=\"%s\" SubSupplier=\"%s\" Network=\"%s\" Code=\"%s\" DepositRule=\"%s\" DepositValue=\"%s\">\n" +
                            "%s\n" +
                            "                <Display>%s</Display>\n" +
                            "                <Selected>%s</Selected>\n" +
                            "            </AvailableRoom>\n",
                    availableRoom.getTotalAvailRoom(),
                    availableRoom.getSupplier(),
                    availableRoom.getSubSupplier(),
                    availableRoom.getNetwork(),
                    availableRoom.getCode(),
                    availableRoom.getDepositRule(),
                    availableRoom.getDepositValue(),
                    rooms,
                    availableRoom.isDisplay()
                    , availableRoom.isSelected()));
        });
        return availableRoomRQ.toString();
    }

    private String buildRoom(List<Room> rooms) {
        StringBuilder roomRQ = new StringBuilder();
        rooms.forEach(room -> {
            String guest = buildGuest(room.getGuests().getGuest());
            String board = buildBoard(room.getBoard());
            String price = buildPrice(room.getPrice());
            String cancelationPolicies = buildCancelationPolicies(room.getCancellationPolicies().getCancellationPolicys());

            roomRQ.append(String.format("<Room Id=\"%s\" Refundable=\"%s\" Packaging=\"%s\" Token=\"%s\">\n" +
                            "<Guests>\n" +
                            "%s" +
                            "</Guests>\n" +
                            "%s" +
                            "  <RoomType Code=\"%s\">%s</RoomType>\n" +
                            "  <Availability Code=\"%s\">%s</Availability>\n" +
                            "%s" +
                            " <CancellationPolicies>\n" +
                            "%s" +
                            "</CancellationPolicies>\n" +
                            "</Room>\n",
                    room.getId(),
                    room.getRefundable(),
                    room.isPackaging(),
                    room.getToken(),
                    guest,
                    board,
                    room.getRoomType().getCode(),
                    room.getRoomType().getDescription(),
                    room.getAvailability().getCode(),
                    room.getAvailability().getDescription(),
                    price,
                    cancelationPolicies));
        });
        return roomRQ.toString();

    }

    private String buildCancelationPolicies(List<CancellationPolicy> cancellationPolicys) {
        StringBuilder cancelationPoliciesRQ = new StringBuilder();
        cancellationPolicys.forEach(cancellationPolicy -> {
            cancelationPoliciesRQ.append(String.format("<CancellationPolicy>\n" +
                            " <WhenApplyDays>%s</WhenApplyDays>\n" +
                            " <WhenApplyType>%s</WhenApplyType>\n" +
                            " <PenaltyType>%s</PenaltyType>\n" +
                            " <PenaltyValue>%s</PenaltyValue>\n" +
                            " <Currency Code=\"%s\"/>\n" +
                            " <CurrencyNett Code=\"%s\"/>\n" +
                            " <Description>%s</Description>\n" +
                            " <NonRefundable>%s</NonRefundable>\n" +
                            " <OnNoShow>%s</OnNoShow>\n" +
                            " </CancellationPolicy>\n", cancellationPolicy.getWhenApplyDays(),
                    cancellationPolicy.getWhenApplyType(),
                    cancellationPolicy.getPenaltyType(),
                    cancellationPolicy.getPenaltyValue(),
                    cancellationPolicy.getCurrency().getCode(),
                    cancellationPolicy.getCurrencyNett().getCode(),
                    cancellationPolicy.getDescription(),
                    cancellationPolicy.isNonRefundable(),
                    cancellationPolicy.isOnNoShow()));

        });
        return cancelationPoliciesRQ.toString();
    }

    private String buildPrice(Price price) {
        return String.format("<Price Currency=\"%s\" Binding=\"\"" +
                        " Commission=\"%s\" Nett=\"%s\"" +
                        " CurrencyNett=\"%s\" RatePrice=\"%s\" DailyRate=\"%s\" CreditConvert=\"%s\" CurrencyNettOriginal=\"%s\" PriceValueOriginal=\"%s\" RatePriceOriginal=\"%s\" DailyRateOriginal=\"%s\">\n" +
                        "  <amount>%s</amount>\n" +
                        "  <freeNight>%s</freeNight>\n" +
                        "</Price>\n",
                price.getCurrency(),
                price.getCommission(),
                price.getNett(),
                price.getCurrencyNett(),
                price.getRatePrice(),
                price.getDailyRate(),
                price.getCreditConvert(),
                price.getCurrencyNettOriginal(),
                price.getPriceValueOriginal(),
                price.getRatePriceOriginal(),
                price.getDailyRateOriginal(),
                price.getAmount(),
                price.isFreeNight());
    }

    private String buildBoard(ObjectSimpleCodeWithSupplier board) {
        return String.format("<Board Code=\"%s\" ShortDescription=\"%s\">%s\n" +
                        "<Supplier Code=\"%s\">%s</Supplier>\n" +
                        "</Board>\n", board.getCode(),
                board.getShortDescription(),
                board.getDescription(), board.getSupplier().getCode(),
                board.getSupplier().getDescription());
    }

    private String buildGuest(List<Guest> guests) {
        StringBuilder stringBuilder = new StringBuilder();
        guests.forEach(guest -> {
            stringBuilder.append(String.format("<Guest Id=\"%s\" PaxType=\"%s\">\n" +
                            "     <Age>%s</Age>\n" +
                            "     <Title>%s</Title>\n" +
                            "     <FirstName>%s</FirstName>\n" +
                            "     <LastName>%s</LastName>\n" +
                            "     <Nationality>--</Nationality>\n" +
                            "     <Email>%s</Email>\n" +
                            "     <Phone>%s</Phone>\n" +
                            "     <Gender>%s</Gender>\n" +
                            "     <BirthDate>%s</BirthDate>\n" +
                            "     <BirthDateDay>%s</BirthDateDay>\n" +
                            "     <BirthDateMonth>%s</BirthDateMonth>\n" +
                            "     <BirthDateYear>%s</BirthDateYear>\n" +
                            "     <PassportNumber></PassportNumber>\n" +
                            "      </Guest>\n",
                    guest.getId(),
                    guest.getPaxType(),
                    guest.getAge(),
                    guest.getTitle(),
                    guest.getFirstName(),
                    guest.getLastName(),
                    guest.getEmail(),
                    guest.getPhone(),
                    guest.getGender(),
                    guest.getBirthDate(),
                    guest.getBirthDateDay(),
                    guest.getBirthDateMonth(),
                    guest.getBirthDateYear()));
        });
        return stringBuilder.toString();
    }

    private String buildAccomodationType(ObjectSimpleCodeWithSupplier accommodationType) {
        return String.format("<AccommodationType Code=\"%s\">%s\n" +
                        "            <Supplier Code=\"--\"/>\n" +
                        "        </AccommodationType>\n",
                accommodationType.getCode(),
                accommodationType.getDescription());
    }

    private String buildHotelCategory(HotelCategory hotelCategory) {
        return String.format("        <HotelCategory Code=\"%s\" Star=\"%s\" Description=\"%s\">\n" +
                        "            <Supplier Code=\"%s\"></Supplier>\n" +
                        "        </HotelCategory>\n", hotelCategory.getCode(),
                hotelCategory.getStar(),
                hotelCategory.getDescription(),
                hotelCategory.getSupplier().getCode());
    }

    private String buildCity(Address address) {
        return String.format("<City Code=\"%s\">\n" +
                        "             <Country Code=\"%s\">\n" +
                        "                 <Name>%s</Name>\n" +
                        "             </Country>\n" +
                        "                 <Name>%s</Name>\n" +
                        "            </City>\n" +
                        "            <Address>%s</Address>\n" +
                        "            <PostalCode>%s</PostalCode>\n" +
                        "            <Latitude>%s</Latitude>\n" +
                        "            <Longitude>%s</Longitude>\n",
                address.getCity().getCode(),
                address.getCity().getCountry().getCode(),
                address.getCity().getCountry().getName(),
                address.getCity().getName(),
                address.getAddress(),
                address.getPostalCode(),
                address.getLatitude(),
                address.getLongitude());
    }

    private String buildSoapCancelHotelBookingRQ(String hotelId) {
        String soapRQ = null;
        try {

            soapRQ = String.format("<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:web=\"http://webservice.chameleonws.com/\">\n" +
                            "   <soapenv:Header/>\n" +
                            "   <soapenv:Body>\n" +
                            "      <web:CancelBooking>\n" +
                            "         <CancelBookingRQ BookingId=\"%s\">\n" +
                            "            <Login User=\"%s\" Password=\"%s\" PasswordEncrypted=\"true\" CmsUser=\"true\"/>\n" +
                            "            <Hotels>\n" +
                            "               <Hotel Id=\"0\"></Hotel>\n" +
                            "            </Hotels>\n" +
                            "         </CancelBookingRQ>\n" +
                            "      </web:CancelBooking>\n" +
                            "   </soapenv:Body>\n" +
                            "</soapenv:Envelope>",
                    hotelId,
                    this.chameleonConnectionParameters.username(),
                    this.chameleonConnectionParameters.password());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return soapRQ;
    }

    private CancelBookingRS cancelHotel(String hotelRequest) {
        AtomicReference<String> chameleonResponse = new AtomicReference<>();
        Mono<com.chameleonglobal.chameleonsetbooking.domain.dto.cancelServiceBooking.SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                .uri("/BookingTransactions")
                .contentType(MediaType.TEXT_XML)
                .bodyValue(hotelRequest)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                .bodyToMono(String.class)
                .map(xmlString -> {
                    try {
                        chameleonResponse.set(xmlString);
                        JAXBContext jaxbContext = JAXBContext.newInstance(com.chameleonglobal.chameleonsetbooking.domain.dto.cancelServiceBooking.SoapEnvelope.class);
                        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                        StringReader reader = new StringReader(xmlString);
                        return (com.chameleonglobal.chameleonsetbooking.domain.dto.cancelServiceBooking.SoapEnvelope) unmarshaller.unmarshal(reader);
                    } catch (JAXBException e) {
                        throw new RuntimeException("Failed to parse XML response", e);
                    }
                })
                .onErrorMap(throwable -> new RuntimeException("Failed to get tour availability", throwable));

        com.chameleonglobal.chameleonsetbooking.domain.dto.cancelServiceBooking.SoapEnvelope soapEnvelope = soapEnvelopeMono.block();
        if (soapEnvelope != null) {
            if (soapEnvelope.getBody() != null) {
                if (soapEnvelope.getBody().getCancelBookingResponse() != null &&
                        soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS() != null ) {

                    if(soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS().getCancellationNote() != null){
                        log.info(soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS().getCancellationNote());
                    }
                    return soapEnvelope.getBody().getCancelBookingResponse().getCancelBookingRS();
                }
            }
        } else {
            throw new ChameleonException(HttpStatus.INTERNAL_SERVER_ERROR,"Failed to cancel hotel");
        }


        return null;
    }


    private BookinghotelBkh bookingHotel(String hotelRequest, CalculatedPrice calculatedPrice) {
        AtomicReference<String> chameleonResponse = new AtomicReference<>();
        Mono<SoapEnvelope> soapEnvelopeMono = this.webClient.post()
                .uri("/BookingTransactions")
                .contentType(MediaType.TEXT_XML)
                .bodyValue(hotelRequest)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("Client error: " + response.statusCode())))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("Server error: " + response.statusCode())))
                .bodyToMono(String.class)
                .map(xmlString -> {
                    try {
                        chameleonResponse.set(xmlString);
                        JAXBContext jaxbContext = JAXBContext.newInstance(SoapEnvelope.class);
                        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                        StringReader reader = new StringReader(xmlString);
                        return (SoapEnvelope) unmarshaller.unmarshal(reader);
                    } catch (JAXBException e) {
                        throw new RuntimeException("Failed to parse XML response", e);
                    }
                })
                .onErrorMap(throwable -> new RuntimeException("[Hotel Booking] - Error on map", throwable));

        SoapEnvelope soapEnvelope = soapEnvelopeMono.block();
        if (soapEnvelope != null) {
            if (soapEnvelope.getBody() != null) {
                if (soapEnvelope.getBody().getServiceBookingResponse() != null) {
                    BookinghotelBkh bookingHotelBkh = createBookingHotelBkh(hotelRequest,
                            chameleonResponse.get(), soapEnvelope.getBody().getServiceBookingResponse().getBookingRS(), calculatedPrice);
                    return bookingHotelBkh;
                }
            }
        }

        return null;
    }

    private String createHotelRQ(Hotel hotel) {
        try {

            JAXBContext context = JAXBContext.newInstance(Hotel.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);

            StringWriter writer = new StringWriter();
            marshaller.marshal(hotel, writer);

            return writer.toString();
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
    }


}
