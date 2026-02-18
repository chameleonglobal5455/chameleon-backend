package com.chameleonglobal.chameleonsetbooking.domain.redis;

import com.chameleonglobal.chameleonsetbooking.domain.dto.commons.Price;
import lombok.*;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Money implements Serializable {
    private Price supplierPrice;

    private String currency;

    private Double amount;
}