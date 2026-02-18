package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EventTicketRequest implements Serializable {
    @JsonProperty("company-id")
    private UUID companyId;

    @JsonProperty("user-id")
    private UUID userId;

    private EventTicket event;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    public static class EventTicket implements Serializable {
        private UUID id;

        private Money money;
    }

}
