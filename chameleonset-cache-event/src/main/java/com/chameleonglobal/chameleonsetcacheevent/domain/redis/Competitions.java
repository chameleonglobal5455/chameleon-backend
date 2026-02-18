package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.redis.om.spring.annotations.Document;
import com.redis.om.spring.annotations.Indexed;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;
import java.util.List;

@Data
@Document("competitions")
@RedisHash(value = "competitions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Competitions implements Serializable {
    @Id
    @Indexed
    private String companyId;

    private List<Competition> competitions;
}
