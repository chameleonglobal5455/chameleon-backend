package com.chameleonglobal.chameleonsetinttravelconnection.domain.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

public class DefaultRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    public record TokenRequest(String grant_type, String username, String password) implements Serializable {}

    public record Token(String status, String access_token, String refresh_token, String token_type, int expires_in) implements Serializable {}

    public record Country(int id, String code, String name) implements Serializable {}

    public record City(IdAndName country, String id, String name) implements Serializable {}

    public record CountryResponse(List<Country> data) implements Serializable {}

    public record IdAndName(int id, String name) implements Serializable {}

    public record IdAndNameResponse(List<IdAndName> data,Meta meta) implements Serializable {}

    public record Meta(Integer last_page) implements Serializable {}

    public record Coordinates(BigDecimal lat, BigDecimal lng) implements Serializable {}

    public record Image(String type , String path) implements Serializable {}

    public record ImageRS(String stadium, String seating) implements Serializable {}

    public record VenueRS(int id, String name, String address, String description, Coordinates coordinates,
                          String postcode, String city, int country, ImageRS images) implements Serializable {}

    public record Venue(int id, String name, String address, String description, Coordinates coordinates,
                        String postcode, String city, int country, List<Image> images) implements Serializable {
        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Venue venue = (Venue) o;
            return Objects.equals(name, venue.name);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(name);
        }
    }

    public record VenueResponse(List<VenueRS> data, Meta meta) implements Serializable {}

    public record VenueById(VenueRS data) implements Serializable {}

    public record Delivery(int id, String name, String description, String price, boolean requires_delivery) implements Serializable {}

    public record DeliveryResponse(List<Delivery> data,Meta meta) implements Serializable {}

    public record Start(String tz, OffsetDateTime local, OffsetDateTime utc, long epoch) implements Serializable {}

    public record Match(Start start, Boolean time_confirmed, int home, int away, int competition, String status) implements Serializable {}

    public record ProductImage(String main, String thumb) implements Serializable {}

    public record EventSubItem(Start start, Start end) implements Serializable {}

    public record EventItem(EventSubItem event) implements Serializable {}

    public record Product(int id, String name, String type, String slug, Match match, String information, String notes,
                          EventItem event, String timetable, String currency, Integer min_order, int max_order,
                          int venue, List<IdAndName> categories, ProductImage images) implements Serializable {}

    public record ProductResponse(List<Product> data, Meta meta) implements Serializable {}

    public record ProductById(Product data) implements Serializable {}

    public record ConnectionParameters(String endPoint, String username, String password) implements Serializable {};

    public record TicketOption(long id, int ticket_category, String name, BigDecimal price, boolean available, int max_purchase_qty, List<Integer> delivery_methods, String notes, String session_name) implements Serializable {}

    public record AvailTicket(int id, String status, List<TicketOption> ticket_options, List<Image> images) implements Serializable {}

    public record AvailTicketResponse(List<AvailTicket> data) implements Serializable {}

    public record TicketCategory(int id, String product_type, int venue, String name, String description, String color, List<Integer> delivery_methods) implements Serializable {}

    public record TicketCategoryResponse(List<TicketCategory> data, Meta meta) implements Serializable {}

    public record Order(String order_num, long created_at, String status, String customer, Invoice invoice, List<String> notes, String currency) implements Serializable {}

    public record Invoice(String invoiceNum, String dueDate, String status, int sub_total, double discount, String discount_reason, double total_amount, double amount_due, List<ProductOrder> products, String invoice, List<String> credit_note, List<String> vouchers) implements Serializable {}

    public record ProductOrder(int id, long tourDate, String name, String ticketOption, String deliveryMethod, int qty, double total, String currency) implements Serializable {}

    public record OrderResponse(List<Order> data, Meta meta) implements Serializable {}

    public record OrderById(Order data) implements Serializable {}

    public record OrderBooking(OrderBookingRequest order) implements Serializable {
    }

    public record OrderBookingRequest(List<ProductBookingRequest> products, String comments) implements Serializable {}

    public record ProductBookingRequest(int product_id, int ticket_option, int quantity, int delivery_method, List<Guest> guests) implements Serializable {}

    public record Guest(String first_name, String last_name, String phone) implements Serializable {}

    public record OrderBookingResponse(OrderDetails order) implements Serializable {}

    public record OrderDetails(String order_no, double total, String currency, String status, List<String> external) implements Serializable {}
}
