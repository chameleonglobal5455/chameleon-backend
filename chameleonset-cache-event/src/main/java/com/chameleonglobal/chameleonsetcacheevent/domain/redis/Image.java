package com.chameleonglobal.chameleonsetcacheevent.domain.redis;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Image {
    private String type;
    private String path;
}
