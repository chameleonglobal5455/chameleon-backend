package com.chameleonglobal.chameleonsetvictorylife.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DefaultRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    public record OrderBooking(OrderBookingRequest order) implements Serializable {
    }

    public record OrderBookingRequest(List<ProductBookingRequest> products, String comments) implements Serializable {
    }

    public record ProductBookingRequest(int product_id, long ticket_option, int quantity, int delivery_method,
                                        List<GuestIntegrations> guests) implements Serializable {
    }

    public record GuestIntegrations(String first_name, String last_name, String nationality,
                                    @JsonProperty("birth-day") LocalDate birthDay, String phone,
                                    @JsonProperty("email") String email) implements Serializable {
    }

    public record Country(int id, String code, String name) implements Serializable {
        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Country country = (Country) o;
            return Objects.equals(code, country.code);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(code);
        }
    }

    public record CountryOneClickedResponse(int id, String code, String name, String iso_code_2,
                                            String iso_code_3) implements Serializable {
    }

    public record TeamInfo(IdAndName team, IdAndName category, IdAndName categoryParent) implements Serializable {}

    public record IdAndName(int id, String name) implements Serializable {
    }

    public record IdAndNameResponse(List<IdAndName> data, Pagination pagination) implements Serializable {
    }

    public record Pagination(Integer total_pages) implements Serializable {
    }

    public record Coordinates(BigDecimal lat, BigDecimal lng) implements Serializable {
    }

    public record Image(String type, String path) implements Serializable {
    }

    public record Venue(int id, String name, String address, String description, Coordinates coordinates,
                        String postcode, String city, int country, List<Image> images,
                        IntegrationInfo integrator) implements Serializable {
    }

    public record IntegrationInfo(Constants.INTEGRATOR integrator, int venueConfigurationId,
                                  int venueId) implements Serializable {
    }


    public record ListCountryOneclicketResponse(List<CountryOneClickedResponse> data,
                                                Pagination pagination) implements Serializable {
    }

    public record Start(String tz, @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX") OffsetDateTime local,
                        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX") OffsetDateTime utc,
                        long epoch) implements Serializable {
    }

    public record Match(Start start, Boolean time_confirmed, int home, int away, int competition,
                        String status) implements Serializable {
    }

    public record ProductImage(String main, String thumb) implements Serializable {
    }

    public record Product(int id, String name, String type, String slug, Match match, String information, String notes,
                          EventItem event, String timetable, String currency, int min_order, int max_order,
                          int venue, List<IdAndName> categories, ProductImage images) implements Serializable {
    }

    public record EventItem(EventSubItem event) implements Serializable {
    }

    public record EventSubItem(Start start, Start end) implements Serializable {
    }

    public record ProductResponse(List<Product> data, Pagination pagination) implements Serializable {
    }

    public record ProductResponseOneClicket(String id, String code, String category_id, String category_name,
                                            String need_ticketing, String published, String ord, BigDecimal price_from,
                                            String date, String city_id, String city_name, String stadium_id,
                                            String location_id, String location_name, String name, String description,
                                            String has_image, String image_src, String url, List<Team> teams,
                                            List<VersionProduct> versions) implements Serializable {
    }

    public record ListProductResponseOneClicket(List<ProductResponseOneClicket> data,
                                                Pagination pagination) implements Serializable {
    }

    public record Team(String team_id, String team_name) implements Serializable {
    }


    public record ProductById(Product data) implements Serializable {
    }

    public record ConnectionParameters(String endPoint, String key, String xToken, String sellerId,
                                       String typeSell) implements Serializable {
    }

    ;

    public record TicketOption(long id, int ticket_category, String name, BigDecimal price, boolean available,
                               int max_purchase_qty, List<Integer> delivery_methods,
                               String notes,String session_name) implements Serializable {
    }

    public record AvailTicket(long id, String status, List<TicketOption> ticket_options,
                              List<Image> images) implements Serializable {
    }

    public record TicketCategory(int id, String product_type, int venue, String name, String description, String color,
                                 List<Integer> delivery_methods) implements Serializable {
        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            TicketCategory that = (TicketCategory) o;
            return Objects.equals(name, that.name);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(name);
        }
    }

    public record ListOneclicketCategories(List<OneclicketCategories> data,
                                           Pagination pagination) implements Serializable {
    }

    public record OneclicketCategories(String id, String parent_id, String published, String ord, String name,
                                       String description, String has_image, String image_src,
                                       String url) implements Serializable {
    }

    public record OneclicketLocation(String id, String name, String has_image, String image_src, String image_title,
                                     String image_description, String published,
                                     List<Version> versions) implements Serializable {
    }

    public record ListOneclicketLocations(List<OneclicketLocation> data,
                                          Pagination pagination) implements Serializable {
    }

    public record Version(String id, String name, String color, String image_src) implements Serializable {
    }

    public record VersionProduct(String id, String published, String buy_multipler, String price, String price_vat,
                                 String price_locked, String price_discount, String price_discount_formula,
                                 String price_final, String stock, String stock_always_available, String ord,
                                 List<String> shippings, String version_name, String version_color,
                                 String version_image_src) implements Serializable {
    }

    public record OrderResponse(Long current_page, Long per_page, Long total_entries, Long balance_sum, Long total_sum,
                                List<OrderBookedResponse> orders) {
    }

    public record OrderBookedResponse(long id, String oid, String order_type, String created_at, String updated_at,
                                      BuyerBookingResponse buyer, String buyer_type, String placer,
                                      SellerBookingResponse seller, String seller_type, String reference,
                                      String balance, String fee, String tax, List<NoteBookingResponse> notes,
                                      String instructions, String service_fee, String additional_expense,
                                      String shipping, String discount, String total, String subtotal, String state,
                                      String buyer_state, String seller_state, boolean consignment, boolean spec,
                                      boolean spec_fulfilled, List<ShipmentSnapshotBookingResponse> shipment_snapshot,
                                      Object minfraud_risk_score, Object was_auto_pended, Object was_auto_accepted,
                                      Object was_auto_canceled, Object fraud_check_status, Object promo_code,
                                      List<PaymentBookingResponse> payments, List<ItemBookingResponse> items,
                                      List<ShipmentBookingResponse> shipments, String name, String ship_to_name,
                                      Object ship_to_company_name, String ship_from_name, String ship_from_address,
                                      String ship_from_phone_number, String pickup_time_range,
                                      String pickup_instructions, String signature_type,
                                      ShipmentSnapshotBookingResponse shipment_snapshot2, Object carrier,
                                      boolean available, Object notes2, int buyer_edit_count, int seller_edit_count,
                                      Object tm_mobile_link, EmailAddressBookingResponse email_address,
                                      List<Object> transfer_verifications, String airbill) {
    }

    public record BuyerBookingResponse(int id, String url, String name, String type,
                                       List<EmailAddressBookingResponse> email_addresses,
                                       List<PhoneNumberBookingResponse> phone_numbers) {
    }

    public record SellerBookingResponse(int id, String url, String name, String type, String location,
                                        BrokerageBookingResponse brokerage) {
    }

    public record BrokerageBookingResponse(int id, String url, String name, String email, String abbreviation) {
    }

    public record EmailAddressBookingResponse(int id, String url, String address, String label, String updated_at) {
    }

    public record PhoneNumberBookingResponse(int id, String label, String number) {
    }

    public record NoteBookingResponse(int id, String content, String created_at, String category, int office_id,
                                      Object order_id, int order_link_id, NotePropertiesBookingResponse properties,
                                      String updated_at, Object user_id, String user_name) {
    }

    public record NotePropertiesBookingResponse(String order_link_participant_type) {
    }

    public record ShipmentSnapshotBookingResponse(int id, String String, Object po_box, String locality,
                                                  String postal_code, String region, String country_code,
                                                  String available, String carrier, String name, String company,
                                                  String label, String email_address, String phone_number,
                                                  String street_address, String extended_address, String cross_street) {
    }

    public record PaymentBookingResponse(int id, String type, String credit_card, String amount, String avs_response,
                                         String avs_response_code, String avs_street_address_response,
                                         String avs_street_address_response_code, String avs_postal_code_response,
                                         String avs_postal_code_response_code, String cvv_response,
                                         String cvv_response_code, int order_link_id, String performed_by,
                                         String created_at, String updated_at, String state, boolean is_refund,
                                         String refunded_from_id, String check_number, String credit_memo_id,
                                         String payment_for_credit_memo_id, String url) {
    }

    public record ItemBookingResponse(int id, int order_item_id, String created_at, String updated_at, String price,
                                      String cost, int quantity, boolean eticket_delivery, boolean eticket_available,
                                      String eticket_downloaded_at, String eticket_downloaded_by,
                                      String eticket_finalized, String eticket_finalized_at, boolean needs_eticket,
                                      boolean needs_sub, TicketGroupBookingResponse ticket_group) {
    }

    public record TicketGroupBookingResponse(String id, String url, int quantity, String retail_price,
                                             String wholesale_price, String face_value, int office_id, int brokerage_id,
                                             String remote_id, String format, String external_notes, String section,
                                             String row, Object seats, String in_hand, String in_hand_on,
                                             boolean instant_delivery, String seller_email,
                                             List<TicketBookingResponse> tickets, EventBookingResponse event) {
    }

    public record TicketBookingResponse(String seat, String purchase_order_id) {
    }

    public record EventBookingResponse(String id, String url, String name, String occurs_at,
                                       VenueBookingResponse venue) {
    }

    public record VenueBookingResponse(String id, String name, AddressBookingResponse address) {
    }

    public record AddressBookingResponse(String locality, String region) {
    }

    public record ShipmentBookingResponse(int id, String url, String type, String state, String cost,
                                          Object courier_company, Object tracking_number, Object tracking_url,
                                          Object transfer_source, Object phone_number, String service_type,
                                          Object service_type_display, List<ShipmentItemBookingResponse> items,
                                          String updated_at, String price) {
    }

    public record ShipmentItemBookingResponse(int id, int quantity, boolean eticket_delivery, boolean eticket_available,
                                              String eticket_downloaded_at, Object eticket_downloaded_by,
                                              TicketGroupBookingResponse ticket_group, String updated_at,
                                              String price) {
    }

    public record Data(int order_id, String order_code) {
    }

    public record OrderBookingResponse(OrderDetails order) implements Serializable {
    }

    public record OrderDetails(String order_no, double total, String currency, String status,
                               List<String> external) implements Serializable {
    }

    //--------------------------
    public record CategoryResponse(int per_page, int page, int total_entries, List<Category> categories) {
    }

    public record Category(String name, int id, String slug, String url, String slug_url, ZonedDateTime updated_at,
                           ParentCategory parent) {
    }

    public record ParentCategory(String name, int id, String slug, String url, String slug_url,
                                 ZonedDateTime updated_at, ParentCategory parent) {
    }

    public record PerformersResponse(int current_page, int per_page, int total_entries, List<Performer> performers) {
    }

    public record Performer(int id, String name, String keywords, String popularity_score, String url, String slug_url,
                            ZonedDateTime updated_at, UpcomingEvents upcoming_events, Meta meta, String slug,
                            Category category) {
    }

    public record UpcomingEvents(String first, String last) {
    }

    public record Meta(String meta_description, String meta_keywords, boolean nofollow, boolean noindex,
                       String canonical_url, String page_title, String header_title, String paragraph_1,
                       String paragraph_2, String paragraph_3, String image) {
    }

    public record VenuesResponse(int current_page, int per_page, int total_entries, List<VenueVictoryLife> venues) {
    }

    public record VenueVictoryLife(int id, String name, String keywords, String popularity_score, String url,
                                   String slug_url, String location, String country_code, ZonedDateTime updated_at,
                                   Address address, UpcomingEvents upcoming_events, String slug) {
    }

    public record Address(String street_address, String extended_address, String locality, String region,
                          String postal_code, String country_code, String location, double latitude, double longitude,
                          String label, ZonedDateTime created_at) {
    }

    public record Event(int available_count, Category category, Configuration configuration, long id,
                        double long_term_popularity_score, String name, String notes, OffsetDateTime occurs_at_local,
                        OffsetDateTime occurs_at, boolean owned_by_office, List<Performance> performances,
                        double popularity_score, int products_count, int products_eticket_count, String promotion_label,
                        String state, boolean tbd, ZonedDateTime updated_at, String url, VenueVictoryLife venue,
                        Requirements requirements) {
    }

    public record Configuration(long id, String url, String name, String fanvenues_key, String ticket_utils_id,
                                SeatingChart seating_chart) {
    }

    public record SeatingChart(String medium, String large) {
    }

    public record Performance(Performer performer, boolean primary) {
    }

    public record Requirements(boolean face_value_display, boolean inclusive_pricing, boolean seat_number_display) {
    }

    public record EventResponse(int current_page, int per_page, int total_entries, List<Event> events) {
    }

    public record TicketGroup(boolean automated, int available_quantity, boolean discounted, boolean eticket,
                              int face_value_display, boolean featured, String format, long id, boolean in_hand,
                              String in_hand_on, boolean instant_delivery, Office office, boolean owned,
                              String public_notes, int quantity, double retail_price, double retail_price_inclusive,
                              String row, String seat_numbers, String section, double service_fee, String signature,
                              List<Integer> splits, String session_name, String type, String view_type,
                              boolean wheelchair, double wholesale_price, double face_value, Double seller_cost) {
    }

    public record Office(int id, String name, Brokerage brokerage) {
    }

    public record Brokerage(int id, String name, String abbreviation) {
    }

    public record TicketResponse(int total_entries, List<TicketGroup> ticket_groups) {
    }

    public record ClientsRequest(List<Client> clients) {
    }

    public record Client(String name, List<EmailAddressGuest> email_addresses, List<PhoneNumberGuest> phone_numbers) {
    }

    public record Clients(List<AddressClient> addresses, String company, List<EmailAddress> email_addresses, String id,
                          String name, String notes, OfficeClient office, String affiliate_store,
                          List<PhoneNumber> phone_numbers, String primary_credit_card, Address primary_shipping_address,
                          Address primary_billing_address, PhoneNumber primary_phone_number,
                          EmailAddress primary_email_address, List<String> tags, String updated_at, String url,
                          String balance, String pnr_id, String commission_junction_sid) {
    }

    public record ClientResponse(List<Clients> clients) {
    }

    public record AddressClient(String region, Double longitude, String extended_address, String label, String locality,
                                String street_address, String name, boolean primary, boolean primary_shipping_address,
                                boolean primary_billing_address, String country_code, String id, Double latitude,
                                String postal_code, boolean po_box) {
    }

    public record EmailAddress(String address, String label, String id, boolean primary) {
    }

    public record EmailAddressGuest(String address, String label, boolean primary) {
    }

    public record PhoneNumber(String label, String extension, String number, String id, String country_code,
                              boolean primary) {
    }

    public record PhoneNumberGuest(String label, String extension, String number, String country_code,
                                   boolean primary) {
    }

    public record OfficeClient(BrokerageClient brokerage, String url, String name, String id, String pcc_code) {
    }

    public record BrokerageClient(String url, String name, String id, String abbreviation) {
    }

    public record Retail(double price, double shipping, double service_fee, double additional_expense,
                         double discount) {
    }

    public record TaxQuoteRequest(long ticket_group_id, int quantity, @JsonIgnore Retail retail) {
    }

    public record TicketQuoteResponse(long ticket_group_id, int quantity, String tax_signature, Wholesale wholesale,
                                      Retail retail) {
    }

    public record RetailTicketQuote(double price, double shipping, double service_fee, double additional_expense,
                                    double discount, double subtotal, double tax, double total) {
    }

    public record Wholesale(double price, double subtotal, double service_fee, double tax, double total) {
    }

    public record Item(long ticket_group_id, int quantity, double price) {
    }

    public record EmailAddressAtributes(String address) {
    }
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ShippedItem(List<Item> items, String type,String service_type ,AddressAttributes address_attributes,PhoneNumberAttributes phone_number_attributes ,String ship_to_name, EmailAddressAtributes email_address_attributes) { }


    public record AddressAttributes(
            String street_address,
            String extended_address,
            String locality,
            String region,
            String postal_code,
            String country_code,
            String label,
            boolean is_primary
    ) {}

    public record PhoneNumberAttributes(
            String extension,
            String number,
            boolean is_primary
    ) {}


    public record Payment(String type, boolean is_complete, double amount) {
    }

    public record Order(List<ShippedItem> shipped_items, List<Payment> payments, double service_fee, double tax,
                        String tax_signature, long client_id, String buyer_reference_number, String external_notes,
                        String internal_notes, long seller_id) {
    }

    public record OrdersRequest(List<Order> orders) {
    }

    public record OrdersRequestCancel(String reason, Long reviewer_id) {
    }

    public record ConfigurationVenueResponse(int current_page, int per_page, int total_entries,
                                             List<ConfigurationVenue> configurations) {
    }

    public record ConfigurationVenue(ZonedDateTime updated_at, String fanvenues_key, boolean primary,
                                     String ticket_utils_id, String name, boolean general_admission, int id,
                                     Integer capacity, VenueCofiguration venue, String url) {
    }

    public record VenueCofiguration(String country_code, String name, String location, int id, String url,
                                    String street_address) {
    }

    public record CancelBookingRequest(String companyId, String bookingRecordId) implements Serializable {
    }

    public record AddressRead(Long id, String label, String name, String street_address, String extended_address, String cross_street, boolean po_box, String locality, String region, String postal_code, String country_code, String latitude, String longitude, boolean primary) {}
    public record EmailAddressRead(Long id, String url, String address, String label, String updated_at) {}
    public record PhoneNumberRead(Long id, String url, String country_code, String number, String extension, String label, String updated_at) {}
    public record VenueAddressRead(String locality, String region) {}
    public record VenueRead(Long id, String name, VenueAddressRead address) {}
    public record EventRead(Long id, String url, String name, String occurs_at, VenueRead venue) {}
    public record SoldAsRead(String id, String url, String name, String occurs_at, VenueRead venue) {}
    public record TicketRead(String seat, String purchase_order_id) {}
    public record TicketGroupRead(String id, String url, int quantity, String retail_price, String wholesale_price, String face_value, Long office_id, String office_name, Long brokerage_id, String brokerage_name, String remote_id, String external_notes, String section, String row, String format, String[] seats, String in_hand, String in_hand_on, boolean instant_delivery, String seller_email, TicketRead[] tickets, EventRead event, SoldAsRead sold_as) {}
    public record OrderItemRead(Long id, Long order_item_id, Long order_item_link_id, Long order_id, String created_at, String updated_at, String price, String cost, int quantity, boolean eticket_delivery, boolean eticket_available, String eticket_updated_at, String eticket_downloaded_at, String eticket_downloaded_by, String eticket_finalized, String eticket_finalized_at, String eticket_pdf_pages, String eticket_file_size, boolean needs_eticket, boolean needs_sub, String[] seats, String[] eticket_thumbnails, boolean has_spec_tickets, TicketGroupRead ticket_group) {}
    public record PaymentRead(Long id, String type, String credit_card, String amount, String avs_response, String avs_response_code, String avs_street_address_response, String avs_street_address_response_code, String avs_postal_code_response, String avs_postal_code_response_code, String cvv_response, String cvv_response_code, Long order_link_id, String performed_by, String created_at, String updated_at, String state, boolean is_refund, Long refunded_from_id, String check_number, Long credit_memo_id, Long payment_for_credit_memo_id, String url) {}
    public record BuyerRead(Long id, String url, String office, String affiliate_store, String name, String company, String[] tags, String updated_at, EmailAddressRead[] email_addresses, PhoneNumberRead[] phone_numbers, AddressRead[] addresses, String primary_shipping_address, String type, String primary_credit_card, String pnr_id) {}
    public record BrokerageRead(Long id, String url, String name, String abbreviation, boolean natb_member, String email, String created_at, String updated_at, boolean master) {}
    public record SellerRead(Long id, String url, AddressRead address, BrokerageRead brokerage, String email_address, String phone, boolean evopay, String type, String name, String pcc_code) {}
    public record CreatedByRead(Long brokerage_id, String affiliate_id, String label, String office_id, String affiliate_store_id, String type) {}
    public record OrderRead(Long id, String oid, String order_type, String placer, BuyerRead buyer, SellerRead seller, BuyerRead client, AddressRead billing_address, String shipping_address, boolean seller_is_pos, String substitute_order_link_id, String minfraud_response, String was_auto_pended, String was_auto_accepted, String was_auto_canceled, String created_by_ip_address, CreatedByRead created_by, boolean spec, boolean isPO, String is_new_inventory, boolean spec_fulfilled, String fraud_check_status, String promo_code, List<OrderItemRead> items, PaymentRead[] payments, String pending_non_refund_payments_total, String seller_state) {}
}



