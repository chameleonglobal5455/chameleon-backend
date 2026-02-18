package com.chameleonglobal.chameleonsetbooking.domain.dto;

import com.chameleonglobal.chameleonsetbooking.domain.model.CityCit;
import com.chameleonglobal.chameleonsetbooking.domain.redis.City;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

@Component
public class LibraryCommons {
    private static final Logger logger = LoggerFactory.getLogger(LibraryCommons.class);

    private static final String ALPHA_NUMERIC_STRING = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String ALPHA_NUMERIC_UPPER_LOWER_STRING = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public static String gerenateRandonToken(int count) {
        StringBuilder builder = new StringBuilder();
        while (count-- != 0) {
            int character = (int) (Math.random() * ALPHA_NUMERIC_STRING.length());
            builder.append(ALPHA_NUMERIC_STRING.charAt(character));
        }
        return builder.toString();
    }

    public static String returnJsonByRequest(Object bookingRequest) {
        ObjectMapper objectMapper = JsonMapper.builder().addModule(new JavaTimeModule()).build();
        String json = "Invalid JSON Object";
        try {
            json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(bookingRequest);
        } catch (JsonProcessingException e) {
            logger.error("Error on parse request object", bookingRequest);
        }

        return json;
    }

    public static XMLGregorianCalendar dateToXMLGregorianCalendar(Date date) {
        GregorianCalendar gcal = new GregorianCalendar();
        gcal.setTime(date);

        XMLGregorianCalendar xgcal = null;
        try {
            xgcal = DatatypeFactory.newInstance().newXMLGregorianCalendar(gcal);
        } catch (DatatypeConfigurationException ex) {
            java.util.logging.Logger.getLogger(LibraryCommons.class.getName()).log(Level.SEVERE, null, ex);
        }

        return xgcal;
    }

    public static Date strToDate(String date, String dateFormat) {
        if (date != null) {
            SimpleDateFormat format = new SimpleDateFormat(dateFormat);
            try {
                return new Date(format.parse(date).getTime());
            } catch (java.text.ParseException ex) {
                java.util.logging.Logger.getLogger(LibraryCommons.class.getName()).log(Level.SEVERE, null, ex);
                return null;
            }
        } else {
            return null;
        }
    }

    public static String hoursAndMinutes(long duration) {
        long hours = TimeUnit.MINUTES.toHours(duration);
        long remainMinute = duration - TimeUnit.HOURS.toMinutes(hours);

        String returnDuration = "";
        if (hours > 0 && hours < 10) {
            returnDuration += hours + " " + "hour" + (hours > 1 ? "s" : "");
        } else {
            returnDuration += String.format("%02d", hours) + " " + "hour" + (hours > 1 ? "s" : "");
        }

        if (remainMinute > 0) {
            if (!returnDuration.isEmpty()) returnDuration += " ";

            returnDuration += String.format(" %02d", remainMinute) + " " + "minute" + (remainMinute > 1 ? "s " : "");
        } else {
            if (hours == 0) {
                returnDuration += remainMinute + " " + "minute";
            }
        }

        return returnDuration;
    }

    public static City buildCityCit(CityCit cityCit, String companyId) {
        if (cityCit == null)
            return null;

        return new City(
                cityCit.getId().toString(),
                companyId,
                cityCit.getCitNameEn(),
                cityCit.getCitNameEs(),
                cityCit.getCitNameFr(),
                cityCit.getCitNameIt(),
                cityCit.getCitNamePt(),
                cityCit.getCitStateProviceEn(),
                cityCit.getCitStateProviceEs(),
                cityCit.getCitStateProviceFr(),
                cityCit.getCitStateProviceIt(),
                cityCit.getCitStateProvicePt(),
                cityCit.getCitLongitude(),
                cityCit.getCitLatitude(),
                new City.Country(
                        cityCit.getCitCountry().getCtrIso2(),
                        cityCit.getCitCountry().getCtrNameEn(),
                        cityCit.getCitCountry().getCtrNameEs(),
                        cityCit.getCitCountry().getCtrNameFr(),
                        cityCit.getCitCountry().getCtrNameIt(),
                        cityCit.getCitCountry().getCtrNamePt()
                )
        );
    }

}
