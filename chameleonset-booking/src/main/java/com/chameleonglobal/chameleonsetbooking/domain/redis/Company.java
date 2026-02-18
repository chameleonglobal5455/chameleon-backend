package com.chameleonglobal.chameleonsetbooking.domain.redis;

import com.redis.om.spring.annotations.Indexed;
import lombok.*;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Company implements Serializable {
    @Indexed
    private String companyId;

    private String companyName;

    @java.beans.ConstructorProperties({"companyId"})
    public Company(final String companyId) {
        this.companyId = companyId;
    }
}