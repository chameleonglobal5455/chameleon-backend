package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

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

    private List<SportTeams> sportTeams;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class SportTeams implements Serializable {
        @Indexed
        private String sportId;

        private boolean isSport;

        private List<Team> teams;
    }
}
