package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.redis.om.spring.annotations.Document;
import com.redis.om.spring.annotations.Indexed;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;

@Data
@Document("sport")
@RedisHash(value = "sport")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Sport implements Serializable {
    @Id
    @Indexed
    private String id;

    @Indexed
    private String companyId;

    private String nameEn;

    private String nameEs;

    private String nameFr;

    private String nameIt;

    private String namePt;

    private String logoPath;

    private boolean isSport;
}
