package com.chameleonglobal.chameleonsetcacheevent.domain.dto;

import com.chameleonglobal.chameleonsetcacheevent.domain.model.CompanyCom;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Company;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Money;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public class DefaultRecord implements Serializable {
    public record TokenAccess(String access_token, int expires_in, int refresh_expires_in,
                              String refresh_token, String token_type, String id_token) implements Serializable {}

    public record Country(int id, String code, String name) implements Serializable {}

    public record IdAndName(int id, String name) implements Serializable {}

    public record TeamInfo(IdAndName team, IdAndName category, IdAndName categoryParent) implements Serializable {}

    public record Coordinates(BigDecimal lat, BigDecimal lng) implements Serializable {}

    public record Image(String type, String path) implements Serializable {}

    public record Venue(int id, String name, String address, String description, Coordinates coordinates,
                        String postcode, String city, int country, List<Image> images, IntegrationInfoVenue integrator) implements Serializable {}

    public record IntegrationInfoVenue(Constants.INTEGRATOR integrator, int venueConfigurationId, int venueId) implements Serializable {}

    public record ProductImage(String main, String thumb) implements Serializable {}

    public record Start(String tz, @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX") OffsetDateTime local,
                        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX") OffsetDateTime utc, long epoch) implements Serializable {}

    public record Match(Start start, Boolean time_confirmed, int home, int away, int competition, String status) implements Serializable {}

    public record EventSubItem(Start start, Start end) implements Serializable {}

    public record EventItem(EventSubItem event) implements Serializable {}

    public record Product(int id, String name, String type, String slug, Match match, String information, String notes,
                          EventItem event, String timetable, String currency, Integer min_order, int max_order,
                          int venue, List<IdAndName> categories, ProductImage images) implements Serializable {}

    public record StringIdAndName(String id, String name) implements Serializable {}

    public record StartMath(String tz, String local, String utc) implements Serializable {}

    public record EventMath(StartMath start, StringIdAndName home, StringIdAndName away, StringIdAndName competition) implements Serializable {}

    public record IntegrationInfo(Constants.INTEGRATOR integrator, String productId) implements Serializable {}

    public record DisplayInfo(@JsonProperty("on-principal-event") boolean onPrincipalEvent,
                              @JsonProperty("on-sport-ticket") boolean onSportTicket) implements Serializable {}

    public record Rule(@JsonProperty("min_order") int minOrder, @JsonProperty("max_order") int maxOrder) implements Serializable {}

    public record Money(String currency, BigDecimal amount) implements Serializable {}

    public record Event(String id, StringIdAndName type, String name, String description,
                        EventMath match, StringIdAndName venue, Rule rule,
                        List<Image> media,
                        @JsonProperty("integration-info") IntegrationInfo integrationInfo,
                        @JsonProperty("display-info") DisplayInfo displayInfo,
                        @JsonProperty("price-from") Money priceFrom) implements Serializable {}

    public record EventSearchCriteria(String venueId, String competitionId, String homeTeamId, String awayTeamId,
                                      String name, String typeId, int page, int size) implements Serializable {}

    public record SearchResult<T>(List<T> items, long total) implements Serializable {}

    public record Delivery(int id, String name, String description, String price, boolean requires_delivery) implements Serializable {}

    public record TicketCategory(int id, String product_type, int venue, String name, String description, String color, List<Integer> delivery_methods) implements Serializable {}

    public record AvailTicket(BigInteger id, String status, List<TicketOption> ticket_options, List<Image> images) implements Serializable {}

    public record TicketOption(long id, int ticket_category, String name, BigDecimal price, boolean available, int max_purchase_qty, List<Integer> delivery_methods, String notes, String session_name) implements Serializable {}

    public record CalculatedPrice(CompanyCom companyCom,
                                  com.chameleonglobal.chameleonsetcacheevent.domain.redis.Money money) implements Serializable {}

    public record MarkupConfig(String mkpType, BigDecimal mkpValue) implements Serializable {}

    public record ConnectionParameters(String endPointToken,String url, String apiKey, String clientSecret, String grant_type, String username, String password) implements Serializable {};
    public record ConnectionParametersChameleonGlobal(String url, String username, String password) implements Serializable {};

    public record TeamAutoComplete(UUID sport, UUID teamId, String name) implements Serializable {}

    public record VenueAutoComplete(UUID venueId, String name) implements Serializable {}

    public record EventAutoComplete(UUID eventId, String name) implements Serializable {}

    public record IPGeoCurrency(String code, String name, String symbol) implements Serializable {}

    public record IPGeoCountryMetadata(String calling_code, String tld, List<String> languages) implements Serializable {}

    public record IPGeoLocation(String continent_code, String continent_name, String country_code2, String country_code3,
                                String country_name, String country_name_official, String country_capital,
                                String state_prov, String state_code, String district, String city,
                                String zipcode, String latitude, String longitude, String is_eu,
                                String country_flag, String geoname_id, String country_emoji) implements Serializable {}

    public record IPGeoLocationReturn(String ip, IPGeoLocation location, IPGeoCountryMetadata country_metadata, IPGeoCurrency currency) implements Serializable {}
}
