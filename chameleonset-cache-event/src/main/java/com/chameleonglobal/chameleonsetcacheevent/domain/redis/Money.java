package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import lombok.*;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Money implements Serializable {
    private String currency;

    private Double amount;
}
