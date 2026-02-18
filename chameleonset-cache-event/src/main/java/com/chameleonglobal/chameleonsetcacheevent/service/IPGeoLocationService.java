package com.chameleonglobal.chameleonsetcacheevent.service;

import com.chameleonglobal.chameleonsetcacheevent.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetcacheevent.domain.model.AirportAir;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.Airport;
import com.chameleonglobal.chameleonsetcacheevent.domain.redis.City;
import com.chameleonglobal.chameleonsetcacheevent.repository.AirportAirRepository;
import com.chameleonglobal.chameleonsetcacheevent.repository.CityCitRepository;
import java.util.Collections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class IPGeoLocationService {
    private static final Logger logger = LoggerFactory.getLogger(IPGeoLocationService.class);

    @Value("${spring.key.ipgeolocation-ipgeo-url}")
    private String ipGeoLocationIpGeoUrl;
    @Value("${spring.key.ipgeolocation-key}")
    private String ipGeoLocationKey;

    private static final String BASE_URL = "https://api.ipgeolocation.io/v2/ipgeo";

    final WebClient webClient;
    final CityCitRepository cityCitRepository;
    final AirportAirRepository airportAirRepository;
    final RestTemplate restTemplate;

    public IPGeoLocationService(WebClient.Builder webClientBuilder, CityCitRepository cityCitRepository, AirportAirRepository airportAirRepository, RestTemplate restTemplate) {
        this.webClient = webClientBuilder.baseUrl(BASE_URL).build();
        this.cityCitRepository = cityCitRepository;
        this.airportAirRepository = airportAirRepository;
        this.restTemplate = restTemplate;
    }

    public Mono<DefaultRecord.IPGeoLocationReturn> searchGeoLocationByIPAddress(String ip) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("apiKey", ipGeoLocationKey)
                        .queryParam("ip", ip)
                        .build())
                .retrieve()
                .bodyToMono(DefaultRecord.IPGeoLocationReturn.class);
    }

    public List<Airport> findAirportByIPAddress(String ipAddress) {
        if (StringUtils.hasText(ipAddress)) {
            DefaultRecord.IPGeoLocationReturn ipGeoLocationReturn = searchGeoLocationByIPAddress(ipAddress).block();
            if ((ipGeoLocationReturn != null) && (StringUtils.hasText(ipGeoLocationReturn.location().latitude())) && (StringUtils.hasText(ipGeoLocationReturn.location().longitude()))) {
                List<AirportAir> airportAirList = airportAirRepository.findAirportRounded(Double.parseDouble(ipGeoLocationReturn.location().latitude()),
                        Double.parseDouble(ipGeoLocationReturn.location().longitude()), 35);
                if (!CollectionUtils.isEmpty(airportAirList)) {
                    logger.info("Airport list found. - {}", airportAirList.size());

                    return airportAirList.stream().map(this::convertToAirport).toList();
                }
            }
        }

        return Collections.emptyList();
    }

    private Airport convertToAirport(AirportAir airportAir) {
        return Airport.builder()
                .id(airportAir.getId().toString())
                .nameEn(airportAir.getAirNameEn())
                .nameEs(airportAir.getAirNameEs())
                .nameFr(airportAir.getAirNameFr())
                .nameIt(airportAir.getAirNameIt())
                .namePt(airportAir.getAirNamePt())
                .iata(airportAir.getAitIatacode())
                .city(airportAir.getAitCity().getId().toString())
                .order(airportAir.getAirOrder())
                .address(Airport.Address.builder()
                        .address1(airportAir.getAirAddress1())
                        .address2(airportAir.getAirAddress2())
                        .postalCode(airportAir.getAirPostalcode())
                        .latitude(airportAir.getAirLatitude().toString())
                        .longitude(airportAir.getAirLongitude().toString())
                        .city(City.builder()
                                .nameEn(airportAir.getAitCity().getCitNameEn())
                                .nameEs(airportAir.getAitCity().getCitNameEs())
                                .nameFr(airportAir.getAitCity().getCitNameFr())
                                .nameIt(airportAir.getAitCity().getCitNameIt())
                                .namePt(airportAir.getAitCity().getCitNamePt())
                                .provinceEn(airportAir.getAitCity().getCitStateProviceEn())
                                .provinceEs(airportAir.getAitCity().getCitStateProviceEs())
                                .provinceFr(airportAir.getAitCity().getCitStateProviceFr())
                                .provinceIt(airportAir.getAitCity().getCitStateProviceIt())
                                .provincePt(airportAir.getAitCity().getCitStateProvicePt())
                                .latitude(airportAir.getAitCity().getCitLatitude())
                                .longitude(airportAir.getAitCity().getCitLongitude())
                                .country(City.Country
                                        .builder()
                                        .iso(airportAir.getAitCity().getCitCountry().getCtrIso2())
                                        .nameEn(airportAir.getAitCity().getCitCountry().getCtrNameEn())
                                        .nameEs(airportAir.getAitCity().getCitCountry().getCtrNameEs())
                                        .nameFr(airportAir.getAitCity().getCitCountry().getCtrNameFr())
                                        .nameIt(airportAir.getAitCity().getCitCountry().getCtrNameIt())
                                        .namePt(airportAir.getAitCity().getCitCountry().getCtrNamePt())
                                        .build())
                                .build())
                        .build())
                .build();
    }
}
