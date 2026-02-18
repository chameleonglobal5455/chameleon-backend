package com.chameleonglobal.chameleonsetsearchengine.domain.redis;

import com.chameleonglobal.chameleonsetsearchengine.domain.dto.DefaultRecord;
import com.chameleonglobal.chameleonsetsearchengine.domain.dto.commons.Price;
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
