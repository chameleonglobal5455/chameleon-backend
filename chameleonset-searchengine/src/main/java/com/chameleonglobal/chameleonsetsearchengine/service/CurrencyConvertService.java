package com.chameleonglobal.chameleonsetsearchengine.service;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.CurrencyConversionResponse;
import com.chameleonglobal.chameleonsetsearchengine.domain.redis.CurrencyConvert;
import com.chameleonglobal.chameleonsetsearchengine.exception.ChameleonException;
import com.chameleonglobal.chameleonsetsearchengine.repository.CurrencyConvertRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.io.Serializable;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
public class CurrencyConvertService implements Serializable {
    @Value("${spring.key.curr-conv-apikey}")
    private String apiKey;

    final RestClient restClient;
    final RedisTemplate<Object, Object> redisTemplate;
    final CurrencyConvertRepository currencyConvertRepository;

    public CurrencyConvertService(RestClient.Builder restClient, RedisTemplate<Object, Object> redisTemplate, CurrencyConvertRepository currencyConvertRepository) {
        this.restClient = restClient
                .baseUrl("https://api.currconv.com/api/v8")
                .build();
        this.redisTemplate = redisTemplate;
        this.currencyConvertRepository = currencyConvertRepository;
    }

    public CurrencyConvert searchCurrencyConvert(String currencyFrom, String currencyTo) {
        String keyCurrency = currencyFrom + "_"  + currencyTo;

        //We will check if we already have it on redis
        Optional<CurrencyConvert> currencyConvert = currencyConvertRepository.findById(keyCurrency);
        if (currencyConvert.isEmpty()) {
            CurrencyConversionResponse response = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/convert")
                            .queryParam("q", keyCurrency)
                            .queryParam("compact", "ultra")
                            .queryParam("apiKey", apiKey)
                            .build())
                    .retrieve()
                    .body(CurrencyConversionResponse.class);

            if (response != null) {
                currencyConvert = Optional.of(new CurrencyConvert(keyCurrency, response.getRates().get(keyCurrency)));

                log.info("Save Currency Convert: {}", currencyConvert.get().getCurrency());

                currencyConvertRepository.save(currencyConvert.get());
                currencyConvertRepository.setExpiration(currencyConvert.get().getCurrency(), (long) 1, TimeUnit.DAYS);
            } else {
                throw new ChameleonException(HttpStatus.NOT_FOUND, "Currency convert not found");
            }
        }

        return currencyConvert.get();
    }
}
