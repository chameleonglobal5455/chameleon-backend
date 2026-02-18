package com.chameleonglobal.chameleonsetvictorylife.domain.dto;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Slf4j
public class LibraryCommons {

    public static  String generateHmacSha256Signature(String secret, String message) throws Exception {
        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKey = new SecretKeySpec(secret.getBytes("UTF-8"), "HmacSHA256");
        sha256_HMAC.init(secretKey);
        byte[] hmacBytes = sha256_HMAC.doFinal(message.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(hmacBytes);
    }

    public static String returnJsonByRequest(Object bookingRequest) {
        ObjectMapper objectMapper = JsonMapper.builder().addModule(new JavaTimeModule()).build();
        String json = "Invalid JSON Object";
        try {
            json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(bookingRequest);
        } catch (JsonProcessingException e) {
            log.error("Error on parse request object", bookingRequest);
        }

        return json;
    }
}
