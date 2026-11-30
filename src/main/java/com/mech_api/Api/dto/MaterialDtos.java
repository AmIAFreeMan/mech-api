package com.mech_api.Api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class MaterialDtos {
    public record MaterialRequest(
            @NotBlank String code,
            @NotBlank String name,
            @NotBlank String category,
            @Positive Double tensileStrengthRm,
            @Positive Double yieldStrengthRp02,
            @Positive Double density
    ) {}

    public record MaterialResponse(
            Long id,
            String code,
            String name,
            String category,
            Double tensileStrengthRm,
            Double yieldStrengthRp02,
            Double density,
            String stressUnit,
            String densityUnit
    ) {}
}
