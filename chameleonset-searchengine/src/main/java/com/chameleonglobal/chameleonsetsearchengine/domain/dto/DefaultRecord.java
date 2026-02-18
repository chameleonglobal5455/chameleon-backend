package com.chameleonglobal.chameleonsetsearchengine.domain.dto;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.Hotel;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.dailytourAsyncPaginator.DailyTour;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.util.List;
import java.util.UUID;

public class DefaultRecord implements Serializable {
    public record TokenAccess(String access_token, int expires_in, int refresh_expires_in,
                              String refresh_token, String token_type, String id_token) implements Serializable {}

    public record FlightRequest(LocalDate date, String from, String to) implements Serializable {}
    public record Guest(int adults, int children, int infants) implements Serializable {}
    public record AirRequest(@JsonProperty("company-id") UUID companyId, @JsonProperty("user-id") UUID userId,
                             Guest passengers, List<FlightRequest> flights) implements Serializable {}
    public record AirDowntownRequest(Guest passengers, List<FlightRequest> flights) implements Serializable {}

    public record Offers(List<Offer> offers, List<FlightSegment> flight_segments) implements Serializable {}
    public record Flight(List<Integer> segments, FareRules fare_rules, String price_class) implements Serializable {}
    public record FareRules(Adult adult, List<String> fare_bases) implements Serializable {}
    public record Adult(Refund refund) implements Serializable {}
    public record Refund(boolean is_permitted) implements Serializable {}
    public record ValidatingCarrier(String iata, String uuid, String name) implements Serializable {}
    public record Price(String currency_code, double airline_base_fare, AirlineBaseFarePerPax airline_base_fare_per_pax,
                        double airline_taxes, AirlineTaxesPerPax airline_taxes_per_pax, double airline_total, Double penalty,
                        double consolidator_fee, double consolidator_discount, double agent_commission, double agent_preset_fee,
                        double agent_extra_fee, PricingOptions pricing_options, AdvancedPricingDetails advanced_pricing_details) implements Serializable {}
    public record AirlineBaseFarePerPax(Double adult, Double child, Double infant) implements Serializable {}
    public record AirlineTaxesPerPax(Double adult, Double child, Double infant) implements Serializable {}
    public record PricingOptions(PassengerCC passenger_cc, AgentCash agent_cash, PassengerCCSinglePayment passenger_cc_single_payment, Custom custom) implements Serializable {}
    public record PassengerCC(List<String> allowed_cc_types, double agent_net_total, AgentNetPerPax agent_net_per_pax, double airline_cc_payment, double merchant_cc_payment, double agency_cash_payment, double passenger_total, PassengerPerPax passenger_per_pax, double airline_agent_markup, double agent_service_fee, double cc_transaction_fee) implements Serializable {}
    public record AgentCash(double agent_net_total, AgentNetPerPax agent_net_per_pax, double agency_cash_payment, double passenger_total, PassengerPerPax passenger_per_pax, double agent_service_fee) implements Serializable {}
    public record PassengerCCSinglePayment(List<String> allowed_cc_types, double agent_net_total, AgentNetPerPax agent_net_per_pax, double airline_cc_payment, double merchant_cc_payment, double agency_cash_payment, double passenger_total, PassengerPerPax passenger_per_pax, double airline_agent_markup, double agent_service_fee, double cc_transaction_fee) implements Serializable {}
    public record Custom(double agent_net_total, AgentNetPerPax agent_net_per_pax, double agency_cash_payment, double passenger_total, PassengerPerPax passenger_per_pax, double agent_service_fee) implements Serializable {}
    public record AgentNetPerPax(Double adult, Double child, Double infant) implements Serializable {}
    public record PassengerPerPax(Double adult, Double child, Double infant) implements Serializable {}
    public record AdvancedPricingDetails(double max_agent_markup, String fare_type, boolean split_payment_allowed, List<String> airline_allowed_cc_types, String source) implements Serializable {}

    //Flight Segment
    public record FlightSegment(DeparturePoint departure_point, String confirmation_number, ArrivalPoint arrival_point,
                         List<TechnicalStop> technical_stops, String booking_class, String cabin, Vehicle vehicle,
                         Baggage baggage, String flight_code, Carrier marketing_carrier, Carrier operating_carrier, List<Offer> offers) implements Serializable {}
    public record DeparturePoint(String city, String iata, String timestamp, String terminal)implements Serializable {}
    public record ArrivalPoint(String city, String iata, String timestamp, String terminal)implements Serializable {}
    public record TechnicalStop() implements Serializable{}
    public record Vehicle(String code, String name)implements Serializable {}
    public record Baggage(List<BaggageItem> adult, List<BaggageItem> child, List<BaggageItem> infant) implements Serializable{}
    public record BaggageItem(int amount, String unit) implements Serializable {}
    public record TimeApiResponse(String currentLocalTime, Offset currentUtcOffset, DstInterval dstInterval, boolean hasDayLightSaving, boolean isDayLightSavingActive, Offset standardUtcOffset, String timeZone) implements java.io.Serializable {}
    public record Offset(long milliseconds, long nanoseconds, long seconds, long ticks) implements java.io.Serializable {}
    public record DstInterval(DstDuration dstDuration, String dstEnd, String dstName, Offset dstOffsetToStandardTime, Offset dstOffsetToUtc, String dstStart) implements java.io.Serializable {}
    public record DstDuration(long bclCompatibleTicks, int days, int hours, int milliseconds, int minutes, long nanosecondOfDay, int seconds, int subsecondNanoseconds, long subsecondTicks, int totalDays, int totalHours, long totalMilliseconds, int totalMinutes, long totalNanoseconds, long totalSeconds, long totalTicks) implements java.io.Serializable {}
    public record TimeZone(TimeZoneItem time_zone) implements Serializable {}
    public record TimeZoneItem(String name, int offset, int offset_with_dst, String date,
            String date_time, String date_time_txt, String date_time_wti, String date_time_ymd,
            double date_time_unix, String time_24, String time_12, int week, int month, int year,
            String yearAbbr, boolean isDst, int dstSavings, boolean dstExists, Object dstStart, Object dstEnd) implements Serializable {}
    public record Geolocation(double lat, double lon) implements java.io.Serializable {}
    public record GreatCircleDistance(double meter, double km, double mile, double nm, double feet) implements java.io.Serializable {}
    public record AirportIata(String icao, String iata, String name, String shortName, String municipalityName, Geolocation location,
                              String country, String timeZone) implements Serializable {}
    public record DistanceIATA(AirportIata from, AirportIata to, GreatCircleDistance greatCircleDistance, String approxFlightTime) implements java.io.Serializable {}

    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @Builder
    public static class Carrier implements Serializable {
        private String iata;
        private String uuid;
        private String name;
        private String logo_path;
    }

    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @Builder
    public static class FlightItemResponse implements Serializable {
        private List<FlightSegment> departure;
        private List<FlightSegment> arrival;
        private List<Offer> offers;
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
    @JsonRootName("money")
    public static class MoneyWithRate implements Serializable {
        @JsonProperty("rate-id")
        private String rateId;

        private String currency;

        private Double taxes;

        private Double amount;
    }

    public record FlightResponse(List<FlightItemResponse> flights) implements Serializable{}
    public record MarkupConfig(String mkpType, BigDecimal mkpValue) implements Serializable {}

    //DailyTour and Hotel Request
    public record ChameleonConnectionParameters(String username, String password, String URL) implements Serializable {}
    public record ProductRequest(@JsonProperty("company-id") UUID companyId, @JsonProperty("user-id") UUID userId,
                                 String token, Constants.LANGUAGES_CODE language, Guest passengers, @JsonProperty("city-id") UUID cityId,
                                 @JsonProperty("event-id") UUID eventId,
                                 @JsonProperty("check-in") LocalDate checkIn, @JsonProperty("check-out") LocalDate checkOut, AvailableRooms availableRoom) implements Serializable {}

    //Transfer Request
    public record Location(Constants.LOCATION_TYPE type, String code, String name, Double latitude, Double longitude) implements Serializable {}
    public record Country(String code, String name) implements Serializable {}
    public record LocationRoute(Country country, Location location) implements Serializable {}
    public record Route(LocalDateTime date, LocationRoute pickup, @JsonProperty("drop-off") LocationRoute drop_off) implements Serializable {}
    public record TransferRequest(@JsonProperty("company-id") UUID companyId, @JsonProperty("user-id") UUID userId,
                                  Constants.LANGUAGES_CODE language, Guest passengers, List<Route> routes) implements Serializable {}
    public record AvailableRooms(List<AvailableRoom> availableRooms) implements Serializable {}
    public record AvailableRoom(List<Room> rooms) implements Serializable {}
    public record Room(Integer id, boolean packaging, List<GuestHotel> guests) implements Serializable {}
    public record GuestHotel(Integer id, String paxType, Integer age, String title, String nationality, String email,String phone,Integer birthdateDay,Integer birthDateMonth, Integer birthDateYear) implements Serializable {};
    public record DetailRequest(@JsonProperty("company-id") UUID companyId, @JsonProperty("user-id") UUID userId, List<DailyTour> dailyTours) implements Serializable {}
    public record HotelDetailRequest(@JsonProperty("company-id") UUID companyId, @JsonProperty("user-id") UUID userId, List<Hotel> hotels) implements Serializable {}
}
