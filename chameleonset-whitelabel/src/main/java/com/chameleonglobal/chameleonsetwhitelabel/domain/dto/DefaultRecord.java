package com.chameleonglobal.chameleonsetwhitelabel.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.ws.rs.core.Link;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class DefaultRecord implements Serializable {
    public record Country(String code, String name) implements Serializable {}

    public record GeoLocation(BigDecimal latitude, BigDecimal longitude) implements Serializable {}

    public record City(Country country, String id, String name, String state, GeoLocation geoLocation) implements Serializable {}

    public record Address(@JsonProperty("address-line1") String addressLine1,
                          @JsonProperty("address-line2") String addressLine2, City city, String postalCode,
                          String phone, String email, String schedule) implements Serializable {}

    public record Contact(String name, Address address) implements Serializable {}

    public record Slider(int sequence, int order, boolean enabled, Constants.MEDIA_TYPE mediaType, String mediaPath) implements Serializable {}

    public record SearchBox(@JsonProperty("color-text") String colorText,
                            String text, List<Slider> sliders) implements Serializable {}

    public record Logo(String header, String footer) implements Serializable {}

    public record ThemeColor(String primary, String secondary) implements Serializable {}

    public record Theme(ThemeColor color) implements Serializable {}

    public record FqaItem(String question, String answer) implements Serializable {}

    public record TypeAndText(String type, String text) implements Serializable {}

    public record Links(@JsonProperty("social-media") List<TypeAndText> socialMedia,
                        @JsonProperty("helpful") List<TypeAndText> helpful) implements Serializable {}

    public record Review(String company, String companyUser, short star, String review, LocalDateTime date) implements Serializable {}

    public record Company(String uuid, String name, Contact contact,
                          @JsonProperty("other-contacts") List<Contact> otherContacts, SearchBox searchBox,
                          Logo logo, Theme theme, List<FqaItem> faqs, Links links, List<Review> reviews) implements Serializable {}

    public record UpdateParamWL(String key, String topic, String code, String value) implements Serializable {}
}
