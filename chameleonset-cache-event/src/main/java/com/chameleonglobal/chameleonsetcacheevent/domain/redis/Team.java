package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.redis.om.spring.annotations.Indexed;
import lombok.*;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Team implements Serializable {
    @Indexed
    private String id;

    private String name;

    private String logoPath;

    @java.beans.ConstructorProperties({"id"})
    public Team(final String id) {
        this.id = id;
    }
}
