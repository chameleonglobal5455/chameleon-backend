package com.chameleonglobal.chameleonsetbooking.domain.redis;

import com.redis.om.spring.annotations.Document;
import com.redis.om.spring.annotations.Indexed;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;
import java.util.List;

@Data
@Document("sportTeam")
@RedisHash(value = "sportTeam")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SportTeam implements Serializable {
    @Id
    @Indexed
    private String companyId;

    @Indexed
    private String sportId;

    private List<Team> teams;
}
