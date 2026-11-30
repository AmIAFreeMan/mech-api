package com.mech_api.Api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class CalculationDtos {
    public record GearStressRequest(
            @Schema(description = "Ultimate tensile strength Rm [MPa]", example = "600.0")
            @NotNull @Positive(message = "Rm must be strictly positive")
            Double rm,

            @Schema(description = "Safety / material factor gr [-]", example = "3.0")
            @NotNull @Positive(message = "Safety factor gr must be strictly positive")
            Double gr,

            @Schema(description = "Velocity factor constant A [m/s] (e.g., 3.0 for commercial cut gears, 6.0 for precision)", example = "3.0")
            @NotNull @Positive(message = "Factor A must be strictly positive")
            Double factorA,

            @Schema(description = "Pitch line velocity V [m/s]", example = "4.5")
            @NotNull @PositiveOrZero(message = "Pitch velocity V cannot be negative")
            Double velocityV
    ) {}

    public record GearStressResponse(
            double allowableStressSigma,
            double staticAllowableStressSigma0,
            double velocityReductionFactor,
            String unit,
            String formulaReference
    ) {}
}