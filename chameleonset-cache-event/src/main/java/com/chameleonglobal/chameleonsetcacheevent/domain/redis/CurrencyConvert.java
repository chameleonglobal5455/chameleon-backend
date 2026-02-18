package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.redis.om.spring.annotations.Document;
import com.redis.om.spring.annotations.Indexed;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Document("currency_convert")
@RedisHash(value = "currency_convert")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CurrencyConvert implements Serializable {
    @Id
    @Indexed
    private String currency;

    private Double amount;
}
