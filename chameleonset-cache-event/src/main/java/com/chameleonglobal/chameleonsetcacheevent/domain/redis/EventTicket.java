package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import lombok.*;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class EventTicket implements Serializable {
    private UUID id;

    private Integrator integrator;

    private List<Ticket> tickets;
}
