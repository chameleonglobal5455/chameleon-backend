package com.chameleonglobal.chameleonsetsearchengine.service;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class SearchLatitudeLongitudeService {
    @Value("${spring.key.timeapi}")
    private String uriTimeAPI;
    @Value("${spring.key.ipgeolocation-timezone-url}")
    private String ipGeoLocationTimezoneURL;
    @Value("${spring.key.ipgeolocation-timezone-key}")
    private String ipGeoLocationTimezoneKey;
    @Value("${spring.key.x-rapidapi-host}")
    private String xRapidApiHost;
    @Value("${spring.key.x-rapidapi-key}")
    private String xRapidApiKey;

    final RestTemplate restTemplate;

    public SearchLatitudeLongitudeService(@Qualifier("externalRestTemplate")RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public DefaultRecord.TimeApiResponse searchLocation(String latitude, String longitude) {
        if (StringUtils.hasText(latitude) && StringUtils.hasText(longitude)) {
            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(List.of(MediaType.APPLICATION_JSON));
            headers.setContentType(MediaType.APPLICATION_JSON);

            return restTemplate.exchange(
                    uriTimeAPI + "?latitude=" + latitude + "&longitude=" + longitude,
                    HttpMethod.GET,
                    new HttpEntity<>(headers),
                    DefaultRecord.TimeApiResponse.class
            ).getBody();
        }
        return null;
    }

    public DefaultRecord.TimeZone searchLocationIPGeoLocation(String latitude, String longitude) {
        if (StringUtils.hasText(latitude) && StringUtils.hasText(longitude)) {
            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(List.of(MediaType.APPLICATION_JSON));
            headers.setContentType(MediaType.APPLICATION_JSON);

            //https://api.ipgeolocation.io/v2/timezone?apiKey=0cfbaff6f5c74698bb2403db5e353c28&lat=-23.431944&long=-46.467778

            return restTemplate.exchange(
                    ipGeoLocationTimezoneURL + "?apiKey=" + ipGeoLocationTimezoneKey + "&lat=" + latitude + "&long=" + longitude,
                    HttpMethod.GET,
                    new HttpEntity<>(headers),
                    DefaultRecord.TimeZone.class
            ).getBody();
        }

        return null;
    }

    public DefaultRecord.DistanceIATA searchLocationIATA(String iataFrom, String iataTo) {
        if (StringUtils.hasText(iataFrom) && StringUtils.hasText(iataTo)) {
            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(List.of(MediaType.APPLICATION_JSON));
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add("x-rapidapi-key", xRapidApiKey);
            headers.add("x-rapidapi-host", xRapidApiHost);

            String urlToProcess = "https://aerodatabox.p.rapidapi.com/airports/iata/" + iataFrom + "/distance-time/" + iataTo + "?flightTimeModel=Standard";

            return restTemplate.exchange(urlToProcess, HttpMethod.GET,  new HttpEntity<>(headers), DefaultRecord.DistanceIATA.class).getBody();
        }

        return null;
    }
}
