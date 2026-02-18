package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.redis.om.spring.annotations.Indexed;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Integrator implements Serializable {
    private String companyId;

    @Indexed
    private String id;

    private String name;

    private String productId;
}