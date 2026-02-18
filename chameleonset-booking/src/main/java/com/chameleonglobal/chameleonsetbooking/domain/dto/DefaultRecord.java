package com.chameleonglobal.chameleonsetbooking.domain.dto;

import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.DailyTour;
import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.Hotel;
import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.TransferItemAvail;
import com.chameleonglobal.chameleonsetbooking.domain.redis.Event;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class DefaultRecord implements Serializable {
    public record TokenAccess(String access_token, int expires_in, int refresh_expires_in,
                              String refresh_token, String token_type, String id_token) implements Serializable {
    }

    public record Guest(@JsonProperty("first-name") String firstName, @JsonProperty("last-name") String lastName,
                        @JsonProperty("middle-name") String middleName, String nationality,
                        String phone, String email,
                        @JsonProperty("birth-day") LocalDate birthDay) implements Serializable {
    }

    public record EventBooking(UUID id, @JsonProperty("ticket-id") String ticketId,
                               @JsonProperty("delivery-id") UUID deliveryId,
                               @JsonProperty("rate-id") UUID rateId, int quantity,
                               List<Guest> guests) implements Serializable {
    }

    public record ChameleonConnectionParameters(String username, String password, String URL) implements Serializable {
    }

    public record Address(String country, String address, String postalCode) implements Serializable {
    }

    public record Card(String holder, String number, String expiryMonth, String expiryYear, String cvv, Address address)
            implements Serializable {
    }

    public record Payment(Constants.PAYMENT_TYPE type, Card card) implements Serializable {
    }

    public record Total(String currency, double amount) implements Serializable {
    }

    public record BookingRequest(@JsonProperty("company-id") UUID companyId, @JsonProperty("user-id") UUID userId,
                                 List<EventBooking> events, List<FlightBookingSetRequest> flights, List<Hotel> hotels,
                                 List<TransferItemAvail> transfers, List<DailyTour> dailyTours, Total total,
                                 String comments, Payment payment) implements Serializable {
    }

    public record Company(UUID id, int sequence, String name) implements Serializable {
    }

    public record BookedBy(Company company, UUID id, String name) implements Serializable {
    }

    public record EventBooked(UUID id, int sequence, Event event, LocalDate create,
                              @JsonProperty("integrator-order") String integratorOrder,
                              int quantity, Constants.BOOKING_STATUS status,
                              @JsonProperty("ticket-id") String ticketId,
                              @JsonProperty("ticket-name") String ticketName,
                              @JsonProperty("delivery-id") String deliveryId,
                              @JsonProperty("delivery-name") String deliveryName,
                              String currency, double amount, String comments) implements Serializable {
    }

    public record EventImage(UUID eventId, int eventMediaSequence, String eventMediaType,
                             String eventMediaPath) implements Serializable {
    }

    public record FlightBooked(UUID id, int sequence, LocalDate create,
                               @JsonProperty("integrator-order") String integratorOrder,
                               @JsonProperty("record-locator") String recordLocator,
                               Constants.BOOKING_STATUS status,
                               String currency, double amount, boolean refund, String comments,
                               Carrier carrier, List<FlightSegment> flightSegments,
                               List<Guest> guests) implements Serializable {
    }

    public record FlightSegment(int segmentSequence, int flightSequence, DeparturePoint departure_point,
                                String confirmation_number,
                                ArrivalPoint arrival_point,
                                List<TechnicalStop> technical_stops, String booking_class, String cabin,
                                Vehicle vehicle,
                                Baggage baggage, String flight_code, Carrier marketing_carrier,
                                Carrier operating_carrier, List<Offer> offers) implements Serializable {
    }

    public record DeparturePoint(String city, String iata, String timestamp, String terminal) implements Serializable {
    }

    public record ArrivalPoint(String city, String iata, String timestamp, String terminal) implements Serializable {
    }

    public record TechnicalStop() implements Serializable {
    }

    public record Vehicle(String code, String name) implements Serializable {
    }

    public record Baggage(List<BaggageItem> adult, List<BaggageItem> child,
                          List<BaggageItem> infant) implements Serializable {
    }

    public record BaggageItem(int amount, String unit) implements Serializable {
    }

    public record Carrier(String iata, String uuid, String name, String logoPath) implements Serializable {
    }

    public record ValidatingCarrier(String iata, String uuid, String name) implements Serializable {
    }

    public record Price(String currency_code, double airline_base_fare, AirlineBaseFarePerPax airline_base_fare_per_pax,
                        double airline_taxes, AirlineTaxesPerPax airline_taxes_per_pax, double airline_total,
                        Double penalty,
                        double consolidator_fee, double consolidator_discount, double agent_commission,
                        double agent_preset_fee,
                        double agent_extra_fee, PricingOptions pricing_options,
                        AdvancedPricingDetails advanced_pricing_details) implements Serializable {
    }

    public record AirlineBaseFarePerPax(Double adult, Double child, Double infant) implements Serializable {
    }

    public record AirlineTaxesPerPax(Double adult, Double child, Double infant) implements Serializable {
    }

    public record PricingOptions(PassengerCC passenger_cc, AgentCash agent_cash,
                                 PassengerCCSinglePayment passenger_cc_single_payment,
                                 Custom custom) implements Serializable {
    }

    public record PassengerCC(List<String> allowed_cc_types, double agent_net_total, AgentNetPerPax agent_net_per_pax,
                              double airline_cc_payment, double merchant_cc_payment, double agency_cash_payment,
                              double passenger_total, PassengerPerPax passenger_per_pax, double airline_agent_markup,
                              double agent_service_fee, double cc_transaction_fee) implements Serializable {
    }

    public record AgentCash(double agent_net_total, AgentNetPerPax agent_net_per_pax, double agency_cash_payment,
                            double passenger_total, PassengerPerPax passenger_per_pax,
                            double agent_service_fee) implements Serializable {
    }

    public record PassengerCCSinglePayment(List<String> allowed_cc_types, double agent_net_total,
                                           AgentNetPerPax agent_net_per_pax, double airline_cc_payment,
                                           double merchant_cc_payment, double agency_cash_payment,
                                           double passenger_total, PassengerPerPax passenger_per_pax,
                                           double airline_agent_markup, double agent_service_fee,
                                           double cc_transaction_fee) implements Serializable {
    }

    public record Custom(double agent_net_total, AgentNetPerPax agent_net_per_pax, double agency_cash_payment,
                         double passenger_total, PassengerPerPax passenger_per_pax,
                         double agent_service_fee) implements Serializable {
    }

    public record AgentNetPerPax(Double adult, Double child, Double infant) implements Serializable {
    }

    public record PassengerPerPax(Double adult, Double child, Double infant) implements Serializable {
    }

    public record AdvancedPricingDetails(double max_agent_markup, String fare_type, boolean split_payment_allowed,
                                         List<String> airline_allowed_cc_types, String source) implements Serializable {
    }

    public record Flight(List<Integer> segments, FareRules fare_rules, String price_class) implements Serializable {
    }

    public record FareRules(Adult adult, List<String> fare_bases) implements Serializable {
    }

    public record Adult(Refund refund) implements Serializable {
    }

    public record Refund(boolean is_permitted) implements Serializable {
    }

    public record FlightBookingSetRequest(FlightRequest flightRequest, List<Guest> guests) implements Serializable {
    }

    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @Builder
    public static class FlightRequest implements Serializable {
        private List<FlightSegment> departure;
        private List<FlightSegment> arrival;
        private Offer offer;
    }

    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @Builder
    public static class Offer implements Serializable {
        private List<Flight> flights;
        private boolean basic_economy;
        private ValidatingCarrier validating_carrier;
        private Price price;
        private MoneyWithRate money;
        private String digest;
        private String alliance;
        private FareRules fare_rules;
        private boolean travel_document_required;
        private boolean date_of_birth_required;
        private String expires_at;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class MoneyWithRate implements Serializable {
        @JsonProperty("rate-id")
        private String rateId;

        private String currency;

        private Double taxes;

        private Double amount;
    }

    public record PaymentReceived(UUID id, LocalDate date, Constants.PAID_STATUS status, Constants.PAYMENT_TYPE paidBy,
                                  String currency, Double amount, String lastCreditCardDigits, String authorization,
                                  String processCode, String notes) implements Serializable {
    }

    @Builder
    public record ReviewList(UUID companyId, Integer companySequence, UUID userId, UUID bookingId, Integer sequence,
                             LocalDateTime date, String review, Integer star,
                             boolean homolog, LocalDateTime dateHomolog,
                             String event, LocalDateTime eventDate) implements Serializable {
    }

    @Builder
    public record Review(UUID bookingId, Integer sequence, LocalDateTime date, String review, Integer star,
                         boolean homolog, LocalDateTime dateHomolog) implements Serializable {
    }

    @Builder
    public record BookingResponse(UUID id, String reference, Constants.BOOKING_STATUS status, LocalDateTime create,
                                  @JsonProperty("last-update") LocalDateTime lastUpdate,
                                  @JsonProperty("booked-by") BookedBy bookedBy, String obs,
                                  @JsonProperty("private-obs") String privateObs,
                                  String ip, List<EventBooked> events, List<FlightBooked> flights,
                                  List<Transfer> transfers, List<HotelBooked> hotels,
                                  List<DailyTourBooked> dailyTours, List<PaymentReceived> payments,
                                  Message message, List<Review> reviews) implements Serializable {
    }

    public record Transfer(UUID id, int sequence, LocalDate create,
                           @JsonProperty("integrator") String integrator,
                           @JsonProperty("integrator-order") String integratorOrder,
                           String code, String name, Constants.BOOKING_STATUS status,
                           LocalDate date, LocalTime time,
                           String vehicleType, String category,
                           String note, Place pickup, Place dropOff,
                           String specification, TransferFlightInfo flight,
                           String currency, double amount, String comments,
                           List<Guest> guests) implements Serializable {
    }

    public record HotelBooked(UUID id, int sequence, LocalDate create,
                              @JsonProperty("integrator") String integrator,
                              @JsonProperty("integrator-order") String integratorOrder,
                              String code, String name, LocalDate checkIn, LocalDate checkOut,
                              Constants.BOOKING_STATUS status, String mealPlan,
                              String category, String destination, String address,
                              String comments, String currency, double amount, List<HotelBookedRoom> hotelBookedRooms,
                              double latitude, double longitude) implements Serializable {
    }


    public record DailyTourBooked(UUID id, int sequence, LocalDate create,
                                  @JsonProperty("integrator") String integrator,
                                  @JsonProperty("integrator-order") String integratorOrder,
                                  String code, String name, LocalDate dateService,
                                  Constants.BOOKING_STATUS status, int duration, String program, String language,
                                  String comments, String notes, String pricesIncluded, String pricesNotIncluded,
                                  String currency, double amount, String modalityDescription) implements Serializable {
    }

    public record HotelBookedRoom(int sequence, String code, String description, String board, String boardName,
                                  List<Guest> guests) implements Serializable {
    }

    public record TransferFlightInfo(String airline, String airport, String number,
                                     LocalTime time) implements Serializable {
    }

    public record Place(Constants.LOCATION_TYPE type, String name, String details) implements Serializable {
    }

    //Objects to Credit Card
    public record PaymentRequest(@JsonProperty("company-id") String companyId, String reference,
                                 CardPayment card) implements Serializable {
    }

    public record CardPayment(String holder, String number, String expiryMonth, String expiryYear, String cvv,
                              String country, String address, String postalCode, String currency,
                              double amount) implements Serializable {
    }

    public record Authorization(Constants.PAYMENT_GATEWAY_STATUS status, String id, String authorizationCode,
                                String detailMessage, boolean captured) implements Serializable {
    }

    public record PaymentResponse(@JsonProperty("company-id") String companyId, String reference, CardPayment card,
                                  Authorization authorization) implements Serializable {
    }

    public record ChargeAndRefundRequest(@JsonProperty("company-id") String companyId,
                                         String authorization) implements Serializable {
    }

    public record ChargeAndRefundResponse(@JsonProperty("company-id") String companyId, String authorization,
                                          Constants.PAYMENT_GATEWAY_STATUS status) implements Serializable {
    }

    //TravelConnection Integration Process
    public record OrderBooking(OrderBookingRequest order) implements Serializable {
    }

    public record OrderBookingRequest(List<ProductBookingRequest> products, String comments) implements Serializable {
    }

    public record ProductBookingRequest(long product_id, long ticket_option, int quantity, long delivery_method,
                                        List<GuestIntegrations> guests) implements Serializable {
    }

    public record GuestIntegrations(String first_name, String last_name, String nationality,
                                    @JsonProperty("birth-day") LocalDate birthDay,
                                    String phone, String email) implements Serializable {
    }

    public record Order(String order_num, long created_at, String status, String customer, Invoice invoice,
                        List<String> notes, String currency) implements Serializable {
    }

    public record Invoice(String invoiceNum, String dueDate, String status, int sub_total, double discount,
                          String discount_reason, double total_amount, double amount_due, List<ProductOrder> products,
                          String invoice, List<String> credit_note, List<String> vouchers) implements Serializable {
    }

    public record DeliveryMethod(int id, String name, double price) implements Serializable {
    }

    public record Ticket_Option(int id, String name, double price,
                                DeliveryMethod delivery_method) implements Serializable {
    }

    public record ProductOrder(int id, String name, String type, boolean time_confirmed, Ticket_Option ticket_option,
                               int qty, double total, String currency) implements Serializable {
    }

    public record OrderBookingResponse(OrderDetails order) implements Serializable {
    }

    public record OrderDetails(String order_no, double total, String currency, String status,
                               List<String> external) implements Serializable {
    }
    //

    //Downtown Integration process
    public record PreliminaryBookRequest(String digest, boolean run_upsell,
                                         @JsonIgnore String companyId) implements Serializable {
    }

    public record PreliminaryBookingResponse(List<OfferPreliminaryBooking> offers,
                                             List<FlightSegmentPreliminaryBooking> flight_segments,
                                             Map<String, String> fare_rule_texts,
                                             List<Object> price_classes) implements Serializable {
    }

    public record OfferPreliminaryBooking(List<FlightPreliminaryBooking> flights, boolean basic_economy,
                                          ValidatingCarrierPreliminaryBooking validating_carrier,
                                          PricePreliminaryBooking price,
                                          String digest, String alliance, FareRulesPreliminaryBooking fare_rules,
                                          boolean travel_document_required, boolean date_of_birth_required,
                                          String expires_at) implements Serializable {
    }

    public record FlightPreliminaryBooking(List<Integer> segments, FareRulesPreliminaryBooking fare_rules,
                                           String price_class) implements Serializable {
    }

    public record ValidatingCarrierPreliminaryBooking(String iata, String uuid, String name) implements Serializable {
    }

    public record FlightSegmentPreliminaryBooking(PointPreliminaryBooking departure_point, String confirmation_number,
                                                  PointPreliminaryBooking arrival_point, List<Object> technical_stops,
                                                  String booking_class, String cabin, VehiclePreliminaryBooking vehicle,
                                                  BaggagePreliminaryBooking baggage, String flight_code,
                                                  CarrierPreliminaryBooking marketing_carrier,
                                                  CarrierPreliminaryBooking operating_carrier) implements Serializable {
    }

    public record FareRulesPreliminaryBooking(AdultFarePreliminaryBooking adult,
                                              List<String> fare_bases) implements Serializable {
    }

    public record PointPreliminaryBooking(String city, String iata, String timestamp,
                                          String terminal) implements Serializable {
    }

    public record AdultFarePreliminaryBooking(RefundPreliminaryBooking refund) implements Serializable {
    }

    public record RefundPreliminaryBooking(boolean is_permitted) implements Serializable {
    }

    public record PricePreliminaryBooking(String currency_code, BigDecimal airline_base_fare,
                                          AirlineBaseFarePerPaxPreliminaryBooking airline_base_fare_per_pax,
                                          BigDecimal airline_taxes,
                                          AirlineTaxesPerPaxPreliminaryBooking airline_taxes_per_pax,
                                          BigDecimal airline_total,
                                          String penalty, BigDecimal consolidator_fee, BigDecimal consolidator_discount,
                                          BigDecimal agent_commission, BigDecimal agent_preset_fee,
                                          BigDecimal agent_extra_fee,
                                          PricingOptionsPreliminaryBooking pricing_options,
                                          AdvancedPricingDetailsPreliminaryBooking advanced_pricing_details) implements Serializable {
    }

    public record VehiclePreliminaryBooking(String code, String name) implements Serializable {
    }

    public record BaggagePreliminaryBooking(List<BaggageDetailPreliminaryBooking> adult, List<Object> child,
                                            List<Object> infant) implements Serializable {
    }

    public record BaggageDetailPreliminaryBooking(BigInteger amount, String unit) {
    }

    public record CarrierPreliminaryBooking(String iata, String uuid, String name) implements Serializable {
    }

    public record AirlineBaseFarePerPaxPreliminaryBooking(BigDecimal adult, Double child,
                                                          Double infant) implements Serializable {
    }

    public record AirlineTaxesPerPaxPreliminaryBooking(TaxDetailPreliminaryBooking adult, Object child,
                                                       Object infant) implements Serializable {
    }

    public record TaxDetailPreliminaryBooking(BigDecimal amount, Object breakdown) implements Serializable {
    }

    public record PricingOptionsPreliminaryBooking(PassengerCCPreliminaryBooking passenger_cc,
                                                   AgentCashPreliminaryBooking agent_cash,
                                                   PassengerCCSinglePaymentPreliminaryBooking passenger_cc_single_payment,
                                                   CustomPricingPreliminaryBooking custom) implements Serializable {
    }

    public record AdvancedPricingDetailsPreliminaryBooking(BigDecimal max_agent_markup, String fare_type,
                                                           boolean split_payment_allowed,
                                                           List<String> airline_allowed_cc_types,
                                                           String source) implements Serializable {
    }

    public record PassengerCCPreliminaryBooking(List<String> allowed_cc_types, BigDecimal agent_net_total,
                                                AgentNetPerPaxPreliminaryBooking agent_net_per_pax,
                                                BigDecimal airline_cc_payment,
                                                BigDecimal merchant_cc_payment, BigDecimal agency_cash_payment,
                                                BigDecimal passenger_total,
                                                PassengerPerPaxPreliminaryBooking passenger_per_pax,
                                                BigDecimal airline_agent_markup,
                                                BigDecimal agent_service_fee,
                                                BigDecimal cc_transaction_fee) implements Serializable {
    }

    public record AgentCashPreliminaryBooking(BigDecimal agent_net_total,
                                              AgentNetPerPaxPreliminaryBooking agent_net_per_pax,
                                              BigDecimal agency_cash_payment, BigDecimal passenger_total,
                                              PassengerPerPaxPreliminaryBooking passenger_per_pax,
                                              BigDecimal agent_service_fee) implements Serializable {
    }

    public record PassengerCCSinglePaymentPreliminaryBooking(List<String> allowed_cc_types, BigDecimal agent_net_total,
                                                             AgentNetPerPaxPreliminaryBooking agent_net_per_pax,
                                                             BigDecimal airline_cc_payment,
                                                             BigDecimal merchant_cc_payment,
                                                             BigDecimal agency_cash_payment, BigDecimal passenger_total,
                                                             PassengerPerPaxPreliminaryBooking passenger_per_pax,
                                                             BigDecimal airline_agent_markup,
                                                             BigDecimal agent_service_fee,
                                                             BigDecimal cc_transaction_fee) implements Serializable {
    }

    public record CustomPricingPreliminaryBooking(BigDecimal agent_net_total,
                                                  AgentNetPerPaxPreliminaryBooking agent_net_per_pax,
                                                  BigDecimal agency_cash_payment, BigDecimal passenger_total,
                                                  PassengerPerPaxPreliminaryBooking passenger_per_pax,
                                                  BigDecimal agent_service_fee) implements Serializable {
    }

    public record AgentNetPerPaxPreliminaryBooking(BigDecimal adult, Double child,
                                                   Double infant) implements Serializable {
    }

    public record PassengerPerPaxPreliminaryBooking(BigDecimal adult, Double child,
                                                    Double infant) implements Serializable {
    }

    public record FlightBookingRequest(String digest, BigDecimal expected_agent_net_price,
                                       List<PassengerBooking> passengers, String payment_option, String phone,
                                       @JsonIgnore String companyId) implements Serializable {
    }

    public record PassengerBooking(AdultBooking adult) {
    }

    public record AdultBooking(String birthday, String first_name, String last_name, String middle_name,
                               String nationality, String sex) implements Serializable {
    }

    public record DowntownBooking(String id, String agent_id, String agency_id, String consortium_id, BigInteger readable_id,
                          boolean is_external, String contact_email, String contact_phone,
                          BookingSourceBookingResponse booking_source, CarrierBookingResponse validating_carrier,
                          List<BookingRecordBookingResponse> booking_records, String created_at, String updated_at,
                          List<InvoiceBookingResponse> sell_invoices, List<InvoiceBookingResponse> refund_invoices,
                          List<Object> payments, boolean temporary, String queue_host_id,
                          List<Object> insurances) implements Serializable {
    }

    public record ContactBookingResponse(String contact_phone, String contact_email) implements Serializable {
    }

    public record BookingSourceBookingResponse(String tag) implements Serializable {
    }

    public record CarrierBookingResponse(String iata, String uuid, String name) implements Serializable {
    }

    public record InvoiceBookingResponse(String id, String created_at, String pricing_option, String currency_code,
                                         BigDecimal merchant_cc_payment_fee,
                                         List<InvoiceItemBookingResponse> tickets) implements Serializable {
    }

    public record InvoiceItemBookingResponse(String id, BigDecimal airline_base_fare, BigDecimal airline_taxes,
                                             BigDecimal penalty,
                                             BigDecimal consolidator_fee, BigDecimal consolidator_discount,
                                             BigDecimal agent_commission,
                                             BigDecimal agent_net_total, BigDecimal passenger_total,
                                             BigDecimal airline_total) implements Serializable {
    }

    public record PriceClassBookingResponse(String code, List<String> descriptions,
                                            String name) implements Serializable {
    }

    public record FlightBookingResponse(List<SegmentBookingResponse> segments, FareRules fare_rules,
                                        PriceClassBookingResponse price_class) implements Serializable {
    }

    public record SegmentBookingResponse(DeparturePointBookingResponse departure_point, String confirmation_number,
                                         ArrivalPointBookingResponse arrival_point, List<Object> technical_stops,
                                         String booking_class, String cabin, VehicleBookingResponse vehicle,
                                         BaggageBookingResponse baggage, String flight_code,
                                         CarrierBookingResponse marketing_carrier,
                                         CarrierBookingResponse operating_carrier) implements Serializable {
    }

    public record PassengerBookingResponse(AdultResponseBooking adult, InfantResponse infant) implements Serializable {
    }

    public record AdultResponseBooking(String id, String name, String middle_name, String surname,
                                       String travel_document, String bonus_card, List<String> passports,
                                       List<String> identity_cards, List<String> bonus_cards, String ktn, String sex,
                                       String birthdate, String nationality,
                                       AirTicketBookingResponse air_ticket) implements Serializable {
    }

    public record InfantResponse(String id, String name, String middle_name, String surname, String travel_document,
                                 String bonus_card, List<String> passports, List<String> identity_cards,
                                 List<String> bonus_cards, String ktn, String sex, String birthdate, String nationality,
                                 AirTicketBookingResponse air_ticket) implements Serializable {
    }

    public record AirTicketBookingResponse(String id, String status, String status_updated_at, String ticket_number,
                                           boolean is_valid, String issue_date,
                                           List<PaxSegmentBookingResponse> pax_segments, List<String> exchanged_tickets,
                                           List<Object> invalid_flight_coupons) implements Serializable {
    }

    public record PaxSegmentBookingResponse(List<String> seats, String flight_coupon,
                                            String status) implements Serializable {
    }

    public record ChangeScopeBookingResponse(List<Object> flights) implements Serializable {
    }

    public record InvoluntaryChangeScopeBookingResponse(List<Object> flights) implements Serializable {
    }

    public record MetadataBookingResponse(List<String> can_refund_context, List<String> can_exchange_context,
                                          List<String> can_void_context, List<String> can_cancel_context,
                                          List<String> can_ticket_context, List<String> can_book_seats_context,
                                          List<String> can_modify_pax) implements Serializable {
    }

    public record LastActionBookingResponse(String type, String started_at, String finished_at,
                                            String result) implements Serializable {
    }

    public record BookingRecordBookingResponse(String id, String source_reference, String record_locator,
                                               String airline_record_locator, Boolean can_ticket, Boolean can_cancel,
                                               Boolean can_void, Boolean can_refund, Boolean can_exchange,
                                               Boolean can_book_seats, Boolean can_modify_pax,
                                               String ticketing_time_limit, String voiding_time_limit,
                                               String fare_price_guarantee_time_limit, FareRules fare_rules,
                                               Map<String, String> fare_rule_texts, List<FlightBookingResponse> flights,
                                               List<PassengerBookingResponse> passengers,
                                               ChangeScopeBookingResponse change_scope,
                                               InvoluntaryChangeScopeBookingResponse involuntary_change_scope,
                                               MetadataBookingResponse metadata, List<Object> problems,
                                               List<Object> follow_up_actions, LastActionBookingResponse last_action,
                                               String synchronized_at) implements Serializable {
    }

    public record DeparturePointBookingResponse(String city, String iata, String timestamp,
                                                String terminal) implements Serializable {
    }

    public record ArrivalPointBookingResponse(String city, String iata, String timestamp,
                                              String terminal) implements Serializable {
    }

    public record VehicleBookingResponse(String code, String name) implements Serializable {
    }

    public record BaggageBookingResponse(List<BaggageItemBookingResponse> adult, List<BaggageItemBookingResponse> child,
                                         List<BaggageItemBookingResponse> infant) implements Serializable {
    }

    public record BaggageItemBookingResponse(BigInteger amount, String unit) implements Serializable {
    }

    public record SendEmailConfig(String to, String cc, String bcc) implements Serializable {
    }

    public record EmailConfirmationBookingRequest(@JsonProperty("company-id") UUID companyId,
                                                  @JsonProperty("user-id") UUID userId,
                                                  @JsonProperty("booking-id") UUID bookingID,
                                                  SendEmailConfig sendEmail) implements Serializable {
    }

    public record MyBooking(UUID id, String reference, Constants.BOOKING_STATUS status, LocalDateTime create,
                            LocalDate eventDate, String event) implements Serializable {
    }

    public record CancelBookingRequest(String companyId, String bookingRecordId) implements Serializable {
    }

    public record CancelBooking(String id, String source_reference, String record_locator,
                                String airline_record_locator, String created_at, Boolean can_ticket,
                                Boolean can_cancel, Boolean can_void, Boolean can_refund, Boolean can_exchange,
                                Boolean can_book_seats, Boolean can_modify_pax, String ticketing_time_limit,
                                String voiding_time_limit, String fare_price_guarantee_time_limit,
                                FareRulesCancel fare_rules, Map<String, String> fare_rule_texts,
                                List<FlightsCancel> flights, List<PassengersCancel> passengers,
                                ChangeScopeCancel change_scope, InvoluntaryChangeScopeCancel involuntary_change_scope,
                                MetadataCancel metadata, List<Object> problems, String synchronized_at,
                                List<Object> follow_up_actions, LastActionCancel last_action) implements Serializable {
    }

    public record FareRulesCancel(FareCancel adult) implements Serializable {
    }

    public record FareCancel(Boolean refund_is_permitted) implements Serializable {
    }

    public record FlightsCancel(List<SegmentCancel> segments, FareRulesCancel fare_rules,
                                String price_class) implements Serializable {
    }

    public record SegmentCancel(DeparturePointCancel departure_point, String confirmation_number,
                                ArrivalPointCancel arrival_point, List<Object> technical_stops, String booking_class,
                                String cabin, VehicleCancel vehicle, BaggageCancel baggage, String flight_code,
                                MarketingCarrierCancel marketing_carrier,
                                OperatingCarrierCancel operating_carrier) implements Serializable {
    }

    public record DeparturePointCancel(String city, String iata, String timestamp,
                                       String terminal) implements Serializable {
    }

    public record ArrivalPointCancel(String city, String iata, String timestamp,
                                     String terminal) implements Serializable {
    }

    public record VehicleCancel(String code, String name) implements Serializable {
    }

    public record BaggageCancel(List<BaggageItemCancel> adult, List<Object> child,
                                List<Object> infant) implements Serializable {
    }

    public record BaggageItemCancel(Integer amount, String unit) implements Serializable {
    }

    public record MarketingCarrierCancel(String iata, String uuid, String name) implements Serializable {
    }

    public record OperatingCarrierCancel(String iata, String uuid, String name) implements Serializable {
    }

    public record PassengersCancel(AdultCancel adult, Object infant) implements Serializable {
    }

    public record AdultCancel(String id, String name, String middle_name, String surname, Object travel_document,
                              Object bonus_card, List<Object> passports, List<Object> identity_cards,
                              List<Object> bonus_cards, Object ktn, String sex, String birthdate, String nationality,
                              AirTicketCancel air_ticket, List<Object> exchanged_tickets) implements Serializable {
    }

    public record AirTicketCancel(String id, String status, String status_updated_at, String ticket_number,
                                  String issue_date, List<PaxSegmentCancel> pax_segments,
                                  List<Object> invalid_flight_coupons, Boolean is_valid) implements Serializable {
    }

    public record ChangeScopeCancel(List<Object> flights) implements Serializable {
    }

    public record InvoluntaryChangeScopeCancel(List<Object> flights) implements Serializable {
    }

    public record MetadataCancel(List<String> can_refund_context, List<String> can_exchange_context,
                                 List<String> can_void_context, List<String> can_cancel_context,
                                 List<String> can_ticket_context, List<String> can_book_seats_context,
                                 List<String> can_modify_pax) implements Serializable {
    }

    public record LastActionCancel(String type, String started_at, String finished_at,
                                   String result) implements Serializable {
    }

    public record PaxSegmentCancel(List<Object> seats, Object flight_coupon, String status) implements Serializable {
    }

    public record FinancialRequest(UUID bookingId, boolean createOnlyCommission) implements Serializable {
    }

    public record Financial(List<AccountsPayable> accountsPayableList,
                            List<AccountsReceivable> accountsReceivableList,
                            Message message) implements Serializable {
    }

    public record Money(String currency, BigDecimal value) implements Serializable {
    }

    public record Message(Constants.MESSAGE_TYPES type, String code, String message,
                          LocalDateTime timestamp) implements Serializable {
    }

    public record AccountInfo(UUID company, Integer companySequence, UUID integrator,
                              UUID user) implements Serializable {
    }

    public record FinancialAccountSimple(UUID uuid, Constants.ACCOUNT_TYPE type, AccountInfo accountInfo,
                                         String name) implements Serializable {
    }

    public record Log(LocalDateTime date, Constants.LOG_TYPE type, String description) implements Serializable {
    }


    public record BookingReference(UUID number, UUID productId, Integer sequence) implements Serializable {
    }

    public record AccountsItem(UUID uuid, BigInteger sequence, Constants.PRODUCT_TYPE type, String description,
                               BookingReference bookingReference,
                               Money total) implements Serializable {
    }

    @JsonPropertyOrder({"uuid", "from", "to", "type", "commissionType", "status", "create", "due", "total", "logs", "items", "payments", "finalClient", "notes"})
    public record AccountsPayable(UUID uuid, FinancialAccountSimple from, FinancialAccountSimple to,
                                  Constants.PAYMENT_TO_TYPE type,
                                  Constants.COMMISSION_TYPE commissionType, Constants.PAYMENT_STATUS status,
                                  LocalDateTime create,
                                  LocalDate due, Money total,
                                  List<Log> logs, List<AccountsItem> items, List<Payment> payments,
                                  String notes) implements Serializable {
    }

    public record Attach(BigInteger sequence, LocalDateTime date, String path) implements Serializable {
    }

    public record AccountsReceivableInvoice(Invoice invoice, LocalDate date) implements Serializable {
    }

    @JsonPropertyOrder({"uuid", "from", "to", "type", "commissionType", "status", "create", "due", "total", "logs", "items", "invoices", "finalClient", "notes"})
    public record AccountsReceivable(UUID uuid, FinancialAccountSimple from, FinancialAccountSimple to,
                                     Constants.PAYMENT_TO_TYPE type,
                                     Constants.COMMISSION_TYPE commissionType, Constants.RECEIVE_STATUS status,
                                     LocalDateTime create,
                                     LocalDate due, Money total,
                                     List<Log> logs, List<AccountsItem> items, List<AccountsReceivableInvoice> invoices,
                                     String notes) implements Serializable {
    }

    public record AddressRead(Long id, String label, String name, String street_address, String extended_address,
                              String cross_street, boolean po_box, String locality, String region, String postal_code,
                              String country_code, String latitude, String longitude, boolean primary) {
    }

    public record EmailAddressRead(Long id, String url, String address, String label, String updated_at) {
    }

    public record PhoneNumberRead(Long id, String url, String country_code, String number, String extension,
                                  String label, String updated_at) {
    }

    public record VenueAddressRead(String locality, String region) {
    }

    public record VenueRead(Long id, String name, VenueAddressRead address) {
    }

    public record EventRead(Long id, String url, String name, String occurs_at, VenueRead venue) {
    }

    public record SoldAsRead(String id, String url, String name, String occurs_at, VenueRead venue) {
    }

    public record TicketRead(String seat, String purchase_order_id) {
    }

    public record TicketGroupRead(String id, String url, int quantity, String retail_price, String wholesale_price,
                                  String face_value, Long office_id, String office_name, Long brokerage_id,
                                  String brokerage_name, String remote_id, String external_notes, String section,
                                  String row, String format, String[] seats, String in_hand, String in_hand_on,
                                  boolean instant_delivery, String seller_email, TicketRead[] tickets, EventRead event,
                                  SoldAsRead sold_as) {
    }

    public record OrderItemRead(Long id, Long order_item_id, Long order_item_link_id, Long order_id, String created_at,
                                String updated_at, String price, String cost, int quantity, boolean eticket_delivery,
                                boolean eticket_available, String eticket_updated_at, String eticket_downloaded_at,
                                String eticket_downloaded_by, String eticket_finalized, String eticket_finalized_at,
                                String eticket_pdf_pages, String eticket_file_size, boolean needs_eticket,
                                boolean needs_sub, String[] seats, String[] eticket_thumbnails,
                                boolean has_spec_tickets, TicketGroupRead ticket_group) {
    }

    public record PaymentRead(Long id, String type, String credit_card, String amount, String avs_response,
                              String avs_response_code, String avs_street_address_response,
                              String avs_street_address_response_code, String avs_postal_code_response,
                              String avs_postal_code_response_code, String cvv_response, String cvv_response_code,
                              Long order_link_id, String performed_by, String created_at, String updated_at,
                              String state, boolean is_refund, Long refunded_from_id, String check_number,
                              Long credit_memo_id, Long payment_for_credit_memo_id, String url) {
    }

    public record BuyerRead(Long id, String url, String office, String affiliate_store, String name, String company,
                            String[] tags, String updated_at, EmailAddressRead[] email_addresses,
                            PhoneNumberRead[] phone_numbers, AddressRead[] addresses, String primary_shipping_address,
                            String type, String primary_credit_card, String pnr_id) {
    }

    public record BrokerageRead(Long id, String url, String name, String abbreviation, boolean natb_member,
                                String email, String created_at, String updated_at, boolean master) {
    }

    public record SellerRead(Long id, String url, AddressRead address, BrokerageRead brokerage, String email_address,
                             String phone, boolean evopay, String type, String name, String pcc_code) {
    }

    public record CreatedByRead(Long brokerage_id, String affiliate_id, String label, String office_id,
                                String affiliate_store_id, String type) {
    }

    public record OrderRead(Long id, String oid, String order_type, String placer, BuyerRead buyer, SellerRead seller,
                            BuyerRead client, AddressRead billing_address, String shipping_address,
                            boolean seller_is_pos, String substitute_order_link_id, String minfraud_response,
                            String was_auto_pended, String was_auto_accepted, String was_auto_canceled,
                            String created_by_ip_address, CreatedByRead created_by, boolean spec, boolean isPO,
                            String is_new_inventory, boolean spec_fulfilled, String fraud_check_status,
                            String promo_code, List<OrderItemRead> items, PaymentRead[] payments,
                            String pending_non_refund_payments_total) {
    }

}

