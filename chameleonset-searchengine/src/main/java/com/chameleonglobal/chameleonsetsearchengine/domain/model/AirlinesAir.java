package com.chameleonglobal.chameleonsetsearchengine.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "airlines_air")
public class AirlinesAir {
    @Id
    @Size(max = 2)
    @Column(name = "air_iata", nullable = false, length = 2)
    private String airIata;

    @Size(max = 3)
    @Column(name = "air_ciao", length = 3)
    private String airCiao;

    @Size(max = 200)
    @NotNull
    @Column(name = "air_name", nullable = false, length = 200)
    private String airName;

    @Size(max = 1000)
    @Column(name = "air_logopath", length = 1000)
    private String airLogopath;

}