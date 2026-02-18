package com.chameleonglobal.chameleonsetbooking.domain.redis;

import com.redis.om.spring.annotations.Document;
import com.redis.om.spring.annotations.Indexed;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;
import java.util.List;

@Data
@Document("competitionTeam")
@RedisHash(value = "competitionTeam")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CompetitionTeam implements Serializable {
    @Id
    @Indexed
    private String id;

    @Indexed
    private String companyId;

    private List<Team> teams;
}
