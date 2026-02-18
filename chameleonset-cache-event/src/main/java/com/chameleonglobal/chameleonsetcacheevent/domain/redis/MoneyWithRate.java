package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MoneyWithRate implements Serializable {
    @JsonProperty("rate-id")
    private String rateId;

    private String currency;

    private Double amount;
}
