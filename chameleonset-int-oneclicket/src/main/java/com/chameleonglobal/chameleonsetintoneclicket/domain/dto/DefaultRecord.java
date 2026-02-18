package com.chameleonglobal.chameleonsetintoneclicket.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

public class DefaultRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    public record OrderBooking(OrderBookingRequest order) implements Serializable {}

    public record OrderBookingRequest(List<ProductBookingRequest> products, String comments) implements Serializable {}

    public record ProductBookingRequest(int product_id, int ticket_option, int quantity, int delivery_method, List<GuestIntegrations> guests) implements Serializable {}

    public record GuestIntegrations(String first_name, String last_name, String nationality , @JsonProperty("birth-day") LocalDate birthDay, String phone) implements Serializable {}

    public record Country(int id, String code, String name) implements Serializable {}

    public record CountryOneClickedResponse(int id, String code,String name, String iso_code_2 , String iso_code_3) implements Serializable {}

    public record IdAndName(int id, String name) implements Serializable {}

    public record IdAndNameResponse(List<IdAndName> data, Pagination pagination) implements Serializable {}

    public record Pagination(Integer total_pages) implements Serializable {}

    public record Coordinates(BigDecimal lat, BigDecimal lng) implements Serializable {}

    public record Image(String type, String path) implements Serializable {}

    public record Venue(int id, String name, String address, String description, Coordinates coordinates,
                        String postcode, String city, int country, List<Image> images) implements Serializable {}

    public record ListCountryOneclicketResponse(List<CountryOneClickedResponse> data, Pagination pagination) implements Serializable {}

    public record Start(String tz, OffsetDateTime local, OffsetDateTime utc, long epoch) implements Serializable {}

    public record Match(Start start, Boolean time_confirmed, int home, int away, int competition, String status) implements Serializable {}

    public record ProductImage(String main, String thumb) implements Serializable {}

    public record Product(int id, String name, String type, String slug, Match match, String information, String notes,
                          String event, String timetable, String currency, int min_order, int max_order,
                          int venue, List<IdAndName> categories, ProductImage images) implements Serializable {}

    public record ProductResponse(List<Product> data, Pagination pagination) implements Serializable {}

    public record ProductResponseOneClicket(String id, String code, String category_id, String category_name, String need_ticketing, String published, String ord, BigDecimal price_from, String date, String city_id, String city_name,String stadium_id ,String location_id, String location_name, String name, String description, String has_image, String image_src, String url, List<Team> teams, List<VersionProduct> versions) implements Serializable {}

    public record ListProductResponseOneClicket(List<ProductResponseOneClicket> data, Pagination pagination) implements Serializable {}

    public record Team(String team_id, String team_name) implements Serializable {}

    public record ProductById(Product data) implements Serializable {}

    public record ConnectionParameters(String endPoint, String apiKey) implements Serializable {};

    public record TicketOption(int id, int ticket_category, String name, BigDecimal price, boolean available, int max_purchase_qty, List<Integer> delivery_methods, String notes, String session_name) implements Serializable {}

    public record AvailTicket(int id, String status, List<TicketOption> ticket_options, List<Image> images) implements Serializable {}

    public record TicketCategory(int id, String product_type, int venue, String name, String description, String color, List<Integer> delivery_methods) implements Serializable {}

    public record ListOneclicketCategories(List<OneclicketCategories> data, Pagination pagination) implements Serializable {}

    public record OneclicketCategories(String id, String parent_id, String published, String ord, String name, String description, String has_image, String image_src, String url) implements Serializable {}

    public record OneclicketLocation(String id, String name, String has_image, String image_src, String image_title, String image_description, String published, List<Version> versions) implements Serializable {}

    public record ListOneclicketLocations(List<OneclicketLocation> data, Pagination pagination) implements Serializable {}

    public record Version(String id, String name, String color, String image_src) implements Serializable {}

    public record VersionProduct(String id, String published, String buy_multipler, String price, String price_vat, String price_locked, String price_discount, String price_discount_formula, String price_final, String stock, String stock_always_available, String ord, List<String>  shippings, String version_name, String version_color, String version_image_src ) implements Serializable {}

    public record OrderResponse(Meta meta, Data data) {}

    public record Meta(String status, int code, List<String> messages) {}

    public record Data(int order_id, String order_code) {}

    public record OrderBookingResponse(OrderDetails order) implements Serializable {}

    public record OrderDetails(String order_no, double total, String currency, String status, List<String> external) implements Serializable {}

}
