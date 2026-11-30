package com.mech_api.Api.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "materials")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Material {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category;

    @Column(name = "tensile_strength_rm", nullable = false)
    private Double tensileStrengthRm; // MPa

    @Column(name = "yield_strength_rp02", nullable = false)
    private Double yieldStrengthRp02; // MPa

    @Column(nullable = false)
    private Double density; // kg/m^3
}