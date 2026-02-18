package com.chameleonglobal.chameleonsetsearchengine.domain.redis;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.Constants;
import com.redis.om.spring.annotations.Document;
import com.redis.om.spring.annotations.Indexed;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;
import java.util.List;

@Data
@Document("calculated_price")
@RedisHash(value = "calculated_price")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CalculatedPrice implements Serializable {
    @Id
    @Indexed
    private String id;

    private Constants.PRODUCT_TYPE productType;

    private Money net;

    private Money taxes;

    private double rate;

    private Money sales;

    private List<Composition> compositions;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class Composition implements Serializable {
        //Commission or Markup
        private String companyId;
        private String type;
        private String percent_or_amount;
        private double config_value;
        private double amount;
    }
}
