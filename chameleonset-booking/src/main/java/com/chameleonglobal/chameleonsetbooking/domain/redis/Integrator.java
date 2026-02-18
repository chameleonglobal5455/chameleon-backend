package com.chameleonglobal.chameleonsetbooking.domain.redis;

import com.redis.om.spring.annotations.Indexed;
import lombok.*;

import java.io.Serializable;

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