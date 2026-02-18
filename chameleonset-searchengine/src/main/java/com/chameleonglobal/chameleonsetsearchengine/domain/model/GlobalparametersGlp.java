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
@Table(name = "globalparameters_glp")
public class GlobalparametersGlp {
    @Id
    @Size(max = 50)
    @Column(name = "glp_code", nullable = false, length = 50)
    private String glpCode;

    @Size(max = 300)
    @NotNull
    @Column(name = "glp_value", nullable = false, length = 300)
    private String glpValue;

}