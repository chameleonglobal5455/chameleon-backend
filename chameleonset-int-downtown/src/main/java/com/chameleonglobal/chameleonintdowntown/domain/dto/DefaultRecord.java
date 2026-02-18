package com.chameleonglobal.chameleonintdowntown.domain.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class DefaultRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    public record FlightRequestSearch(LocalDate date, String from, String to) implements Serializable {}
    public record Guest(BigInteger adults, BigInteger children, BigInteger infants) implements Serializable {}
    public record AirRequest(Guest passengers, List<FlightRequestSearch> flights) implements Serializable {}
    public record ConnectionParameters(String endPointToken,String url, String apiKey, String clientSecret, String grant_type, String username, String password) implements Serializable {};
    public record OAuthTokenResponse(String access_token, BigInteger expires_in, String id_token, String refresh_token, String scope, String token_type) implements Serializable {};
    public record Offers(List<Offer> offers, List<FlightSegment> flight_segments) implements Serializable {}
    public record Offer(List<Flight> flights, boolean basic_economy, ValidatingCarrier validating_carrier, Price price, String digest, String alliance, FareRules fare_rules, boolean travel_document_required, boolean date_of_birth_required, String expires_at) implements Serializable {}
    public record Flight(List<Integer> segments, FareRules fare_rules, String price_class) implements Serializable {}
    public record FareRules(Adult adult, List<String> fare_bases) implements Serializable {}
    public record Adult(Refund refund) implements Serializable {}
    public record Refund(boolean is_permitted) implements Serializable {}
    public record ValidatingCarrier(String iata, String uuid, String name) implements Serializable {}
    public record Price(String currency_code, BigDecimal airline_base_fare, AirlineBaseFarePerPax airline_base_fare_per_pax, BigDecimal airline_taxes, AirlineTaxesPerPax airline_taxes_per_pax, BigDecimal airline_total, Double penalty, BigDecimal consolidator_fee, BigDecimal consolidator_discount, BigDecimal agent_commission, BigDecimal agent_preset_fee, BigDecimal agent_extra_fee, PricingOptions pricing_options, AdvancedPricingDetails advanced_pricing_details) implements Serializable {}
    public record AirlineBaseFarePerPax(Double adult, Double child, Double infant) implements Serializable {}
    public record AirlineTaxesPerPax(Double adult, Double child, Double infant) implements Serializable {}
    public record PricingOptions(PassengerCC passenger_cc, AgentCash agent_cash, PassengerCCSinglePayment passenger_cc_single_payment, Custom custom) implements Serializable {}
    public record PassengerCC(List<String> allowed_cc_types, BigDecimal agent_net_total, AgentNetPerPax agent_net_per_pax, BigDecimal airline_cc_payment, BigDecimal merchant_cc_payment, BigDecimal agency_cash_payment, BigDecimal passenger_total, PassengerPerPax passenger_per_pax, BigDecimal airline_agent_markup, BigDecimal agent_service_fee, BigDecimal cc_transaction_fee) implements Serializable {}
    public record AgentCash(BigDecimal agent_net_total, AgentNetPerPax agent_net_per_pax, BigDecimal agency_cash_payment, BigDecimal passenger_total, PassengerPerPax passenger_per_pax, BigDecimal agent_service_fee) implements Serializable {}
    public record PassengerCCSinglePayment(List<String> allowed_cc_types, BigDecimal agent_net_total, AgentNetPerPax agent_net_per_pax, BigDecimal airline_cc_payment, BigDecimal merchant_cc_payment, BigDecimal agency_cash_payment, BigDecimal passenger_total, PassengerPerPax passenger_per_pax, BigDecimal airline_agent_markup, BigDecimal agent_service_fee, BigDecimal cc_transaction_fee) implements Serializable {}
    public record Custom(BigDecimal agent_net_total, AgentNetPerPax agent_net_per_pax, BigDecimal agency_cash_payment, BigDecimal passenger_total, PassengerPerPax passenger_per_pax, BigDecimal agent_service_fee) implements Serializable {}
    public record AgentNetPerPax(Double adult, Double child, Double infant) implements Serializable {}
    public record PassengerPerPax(Double adult, Double child, Double infant) implements Serializable {}
    public record AdvancedPricingDetails(BigDecimal max_agent_markup, String fare_type, boolean split_payment_allowed, List<String> airline_allowed_cc_types, String source) implements Serializable {}
    public record SearchRequest(List<String> cabin, String carriers, boolean exclude_basic_economy, String fare_types, Passengers passengers, List<FlightRequest> flights, List<String> sources) implements Serializable {}
    public record Passengers(BigInteger adults, BigInteger children, BigInteger infants) implements Serializable {}
    public record FlightRequest(String date, String from, String to) implements Serializable {}
    public record PreliminaryBookRequest(String digest, boolean run_upsell) implements Serializable {}
    public record PreliminaryBookingResponse(List<OfferPreliminaryBooking> offers, List<FlightSegmentPreliminaryBooking> flight_segments, Map<String,String> fare_rule_texts, List<Object> price_classes) implements Serializable {}
    public record OfferPreliminaryBooking(List<FlightPreliminaryBooking> flights, boolean basic_economy, ValidatingCarrierPreliminaryBooking validating_carrier, PricePreliminaryBooking price, String digest, String alliance, FareRulesPreliminaryBooking fare_rules, boolean travel_document_required, boolean date_of_birth_required, String expires_at) implements Serializable {}
    public record FlightPreliminaryBooking(List<Integer> segments, FareRulesPreliminaryBooking fare_rules, String price_class) implements Serializable {}
    public record ValidatingCarrierPreliminaryBooking(String iata, String uuid, String name) implements Serializable {}
    public record PricePreliminaryBooking(String currency_code, BigDecimal airline_base_fare, AirlineBaseFarePerPaxPreliminaryBooking airline_base_fare_per_pax, BigDecimal airline_taxes, AirlineTaxesPerPaxPreliminaryBooking airline_taxes_per_pax, BigDecimal airline_total, String penalty, BigDecimal consolidator_fee, BigDecimal consolidator_discount, BigDecimal agent_commission, BigDecimal agent_preset_fee, BigDecimal agent_extra_fee, PricingOptionsPreliminaryBooking pricing_options, AdvancedPricingDetailsPreliminaryBooking advanced_pricing_details) implements Serializable {}
    public record AirlineBaseFarePerPaxPreliminaryBooking(BigDecimal adult, Double child, Double infant) implements Serializable {}
    public record AirlineTaxesPerPaxPreliminaryBooking(TaxDetailPreliminaryBooking adult, Object child, Object infant) implements Serializable {}
    public record TaxDetailPreliminaryBooking(BigDecimal amount, Object breakdown) implements Serializable{}
    public record PricingOptionsPreliminaryBooking(PassengerCCPreliminaryBooking passenger_cc, AgentCashPreliminaryBooking agent_cash, PassengerCCSinglePaymentPreliminaryBooking passenger_cc_single_payment, CustomPricingPreliminaryBooking custom) implements Serializable{}
    public record PassengerCCPreliminaryBooking(List<String> allowed_cc_types, BigDecimal agent_net_total, AgentNetPerPaxPreliminaryBooking agent_net_per_pax, BigDecimal airline_cc_payment, BigDecimal merchant_cc_payment, BigDecimal agency_cash_payment, BigDecimal passenger_total, PassengerPerPaxPreliminaryBooking passenger_per_pax, BigDecimal airline_agent_markup, BigDecimal agent_service_fee, BigDecimal cc_transaction_fee) implements Serializable{}
    public record AgentCashPreliminaryBooking(BigDecimal agent_net_total, AgentNetPerPaxPreliminaryBooking agent_net_per_pax, BigDecimal agency_cash_payment, BigDecimal passenger_total, PassengerPerPaxPreliminaryBooking passenger_per_pax, BigDecimal agent_service_fee) implements Serializable {}
    public record PassengerCCSinglePaymentPreliminaryBooking(List<String> allowed_cc_types, BigDecimal agent_net_total, AgentNetPerPaxPreliminaryBooking agent_net_per_pax, BigDecimal airline_cc_payment, BigDecimal merchant_cc_payment, BigDecimal agency_cash_payment, BigDecimal passenger_total, PassengerPerPaxPreliminaryBooking passenger_per_pax, BigDecimal airline_agent_markup, BigDecimal agent_service_fee, BigDecimal cc_transaction_fee) implements Serializable{}
    public record CustomPricingPreliminaryBooking(BigDecimal agent_net_total, AgentNetPerPaxPreliminaryBooking agent_net_per_pax, BigDecimal agency_cash_payment, BigDecimal passenger_total, PassengerPerPaxPreliminaryBooking passenger_per_pax, BigDecimal agent_service_fee) implements Serializable{}
    public record AgentNetPerPaxPreliminaryBooking(BigDecimal adult, Double child, Double infant) implements Serializable{}
    public record PassengerPerPaxPreliminaryBooking(BigDecimal adult, Double child, Double infant)implements Serializable {}
    public record AdvancedPricingDetailsPreliminaryBooking(BigDecimal max_agent_markup, String fare_type, boolean split_payment_allowed, List<String> airline_allowed_cc_types, String source) implements Serializable{}
    public record FareRulesPreliminaryBooking(AdultFarePreliminaryBooking adult, List<String> fare_bases) implements Serializable{}
    public record AdultFarePreliminaryBooking(RefundPreliminaryBooking refund) implements Serializable{}
    public record RefundPreliminaryBooking(boolean is_permitted) implements Serializable{}
    public record FlightSegmentPreliminaryBooking(PointPreliminaryBooking departure_point, String confirmation_number, PointPreliminaryBooking arrival_point, List<Object> technical_stops, String booking_class, String cabin, VehiclePreliminaryBooking vehicle, BaggagePreliminaryBooking baggage, String flight_code, CarrierPreliminaryBooking marketing_carrier, CarrierPreliminaryBooking operating_carrier) implements Serializable{}
    public record PointPreliminaryBooking(String city, String iata, String timestamp, String terminal) implements Serializable{}
    public record VehiclePreliminaryBooking(String code, String name) implements Serializable{}
    public record BaggagePreliminaryBooking(List<BaggageDetailPreliminaryBooking> adult, List<Object> child, List<Object> infant) implements Serializable{}
    public record BaggageDetailPreliminaryBooking(BigInteger amount, String unit) {}
    public record CarrierPreliminaryBooking(String iata, String uuid, String name)implements Serializable {}
    public record BookingRequest(String digest, BigDecimal expected_agent_net_price, List<PassengerBooking> passengers, String payment_option, String phone)implements Serializable { }
    public record PassengerBooking(AdultBooking adult) { }
    public record AdultBooking(String birthday, String first_name, String last_name, String middle_name, String nationality, String sex) implements Serializable{}
    public record FlightSegment(DeparturePoint departure_point, String confirmation_number, ArrivalPoint arrival_point, List<TechnicalStop> technical_stops, String booking_class, String cabin, Vehicle vehicle, Baggage baggage, String flight_code, Carrier marketing_carrier, Carrier operating_carrier)implements Serializable {}
    public record DeparturePoint(String city, String iata, String timestamp, String terminal)implements Serializable {}
    public record ArrivalPoint(String city, String iata, String timestamp, String terminal)implements Serializable {}
    public record TechnicalStop() implements Serializable{}
    public record Vehicle(String code, String name)implements Serializable {}
    public record Baggage(List<BaggageItem> adult, List<BaggageItem> child, List<BaggageItem> infant) implements Serializable{}
    public record BaggageItem(BigInteger amount, String unit) implements Serializable {}
    public record Carrier(String iata, String uuid, String name) implements Serializable{}
    public record CarrierBookingResponse(String iata, String uuid, String name) implements Serializable {}
    public record BookingSourceBookingResponse(String tag) implements Serializable {}
    public record ContactBookingResponse(String contact_phone, String contact_email) implements Serializable {}
    public record DeparturePointBookingResponse(String city, String iata, String timestamp, String terminal) implements Serializable {}
    public record ArrivalPointBookingResponse(String city, String iata, String timestamp, String terminal) implements Serializable {}
    public record VehicleBookingResponse(String code, String name) implements Serializable {}
    public record BaggageItemBookingResponse(BigInteger amount, String unit) implements Serializable {}
    public record PriceClassBookingResponse(String code, List<String> descriptions, String name) implements Serializable {}
    public record BaggageBookingResponse(List<BaggageItemBookingResponse> adult, List<BaggageItemBookingResponse> child, List<BaggageItemBookingResponse> infant) implements Serializable {}
    public record SegmentBookingResponse(DeparturePointBookingResponse departure_point, String confirmation_number, ArrivalPointBookingResponse arrival_point, List<Object> technical_stops, String booking_class, String cabin, VehicleBookingResponse vehicle, BaggageBookingResponse baggage, String flight_code, CarrierBookingResponse marketing_carrier, CarrierBookingResponse operating_carrier) implements Serializable {}
    public record FlightBookingResponse(List<SegmentBookingResponse> segments, FareRules fare_rules, PriceClassBookingResponse price_class) implements Serializable {}
    public record PassengerBookingResponse(AdultResponseBooking adult,InfantResponse infant) implements Serializable {}
    public record AdultResponseBooking(String id, String name, String middle_name, String surname, String travel_document,String bonus_card,List<String> passports,List<String> identity_cards,List<String> bonus_cards, String ktn,String sex ,String birthdate, String nationality, AirTicketBookingResponse air_ticket) implements Serializable {}
    public record InfantResponse(String id, String name, String middle_name, String surname, String travel_document,String bonus_card,List<String> passports,List<String> identity_cards,List<String> bonus_cards, String ktn,String sex ,String birthdate, String nationality, AirTicketBookingResponse air_ticket) implements Serializable {}
    public record AirTicketBookingResponse(String id, String status, String status_updated_at, String ticket_number, boolean is_valid, String issue_date, List<PaxSegmentBookingResponse> pax_segments, List<String> exchanged_tickets, List<Object> invalid_flight_coupons) implements Serializable {}
    public record PaxSegmentBookingResponse(List<String> seats , String flight_coupon, String status) implements Serializable {}
    public record ChangeScopeBookingResponse(List<Object> flights) implements Serializable {}
    public record InvoluntaryChangeScopeBookingResponse(List<Object> flights) implements Serializable {}
    public record MetadataBookingResponse(List<String> can_refund_context, List<String> can_exchange_context, List<String> can_void_context, List<String> can_cancel_context, List<String> can_ticket_context, List<String> can_book_seats_context, List<String> can_modify_pax) implements Serializable {}
    public record LastActionBookingResponse(String type, String started_at, String finished_at, String result) implements Serializable {}
    public record BookingRecordBookingResponse(String id, String source_reference, String record_locator, String airline_record_locator, Boolean can_ticket, Boolean can_cancel, Boolean can_void, Boolean can_refund, Boolean can_exchange, Boolean can_book_seats, Boolean can_modify_pax, String ticketing_time_limit, String voiding_time_limit, String fare_price_guarantee_time_limit, FareRules fare_rules, Map<String,String> fare_rule_texts, List<FlightBookingResponse> flights, List<PassengerBookingResponse> passengers, ChangeScopeBookingResponse change_scope, InvoluntaryChangeScopeBookingResponse involuntary_change_scope, MetadataBookingResponse metadata, List<Object> problems, List<Object> follow_up_actions, LastActionBookingResponse last_action, String synchronized_at) implements Serializable {}
    public record InvoiceItemBookingResponse(String id, BigDecimal airline_base_fare, BigDecimal airline_taxes, BigDecimal penalty, BigDecimal consolidator_fee, BigDecimal consolidator_discount, BigDecimal agent_commission, BigDecimal agent_net_total, BigDecimal passenger_total, BigDecimal airline_total) implements Serializable {}
    public record InvoiceBookingResponse(String id, String created_at, String pricing_option, String currency_code, BigDecimal merchant_cc_payment_fee, List<InvoiceItemBookingResponse> tickets) implements Serializable {}
    public record Booking(String id, String agent_id, String agency_id, String consortium_id, BigInteger readable_id, boolean is_external, String contact_email, String contact_phone, BookingSourceBookingResponse booking_source, CarrierBookingResponse validating_carrier, List<BookingRecordBookingResponse> booking_records, String created_at, String updated_at, List<InvoiceBookingResponse> sell_invoices, List<InvoiceBookingResponse> refund_invoices, List<Object> payments, boolean temporary, String queue_host_id, List<Object> insurances) implements Serializable {}
    public record CancelBookingRequest(String companyId, String bookingRecordId) implements Serializable {}
    public record CancelBooking(String id, String source_reference, String record_locator, String airline_record_locator, String created_at, Boolean can_ticket, Boolean can_cancel, Boolean can_void, Boolean can_refund, Boolean can_exchange, Boolean can_book_seats, Boolean can_modify_pax, String ticketing_time_limit, String voiding_time_limit, String fare_price_guarantee_time_limit, FareRulesCancel fare_rules, Map<String,String>  fare_rule_texts, List<FlightsCancel> flights, List<PassengersCancel> passengers, ChangeScopeCancel change_scope, InvoluntaryChangeScopeCancel involuntary_change_scope, MetadataCancel metadata, List<Object> problems, String synchronized_at, List<Object> follow_up_actions, LastActionCancel last_action) implements Serializable {}
    public record FareRulesCancel(FareCancel adult) implements Serializable {}
    public record FareCancel(Boolean refund_is_permitted) implements Serializable {}
    public record FlightsCancel(List<SegmentCancel> segments, FareRulesCancel fare_rules, String price_class) implements Serializable {}
    public record SegmentCancel(DeparturePointCancel departure_point, String confirmation_number, ArrivalPointCancel arrival_point, List<Object> technical_stops, String booking_class, String cabin, VehicleCancel vehicle, BaggageCancel baggage, String flight_code, MarketingCarrierCancel marketing_carrier, OperatingCarrierCancel operating_carrier) implements Serializable {}
    public record DeparturePointCancel(String city, String iata, String timestamp, String terminal) implements Serializable {}
    public record ArrivalPointCancel(String city, String iata, String timestamp, String terminal) implements Serializable {}
    public record VehicleCancel(String code, String name) implements Serializable {}
    public record BaggageCancel(List<BaggageItemCancel> adult, List<Object> child, List<Object> infant) implements Serializable {}
    public record BaggageItemCancel(Integer amount, String unit) implements Serializable {}
    public record MarketingCarrierCancel(String iata, String uuid, String name) implements Serializable {}
    public record OperatingCarrierCancel(String iata, String uuid, String name) implements Serializable {}
    public record PassengersCancel(AdultCancel adult, Object infant) implements Serializable {}
    public record AdultCancel(String id, String name, String middle_name, String surname, Object travel_document, Object bonus_card, List<Object> passports, List<Object> identity_cards, List<Object> bonus_cards, Object ktn, String sex, String birthdate, String nationality, AirTicketCancel air_ticket, List<Object> exchanged_tickets) implements Serializable {}
    public record AirTicketCancel(String id, String status, String status_updated_at, String ticket_number, String issue_date, List<PaxSegmentCancel> pax_segments, List<Object> invalid_flight_coupons, Boolean is_valid) implements Serializable {}
    public record PaxSegmentCancel(List<Object> seats, Object flight_coupon, String status) implements Serializable {}
    public record ChangeScopeCancel(List<Object> flights) implements Serializable {}
    public record InvoluntaryChangeScopeCancel(List<Object> flights) implements Serializable {}
    public record MetadataCancel(List<String> can_refund_context, List<String> can_exchange_context, List<String> can_void_context, List<String> can_cancel_context, List<String> can_ticket_context, List<String> can_book_seats_context, List<String> can_modify_pax) implements Serializable {}
    public record LastActionCancel(String type, String started_at, String finished_at, String result) implements Serializable {}
}
