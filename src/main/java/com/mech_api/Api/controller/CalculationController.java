package com.mech_api.Api.controller;

import com.mech_api.Api.dto.CalculationDtos.GearStressRequest;
import com.mech_api.Api.dto.CalculationDtos.GearStressResponse;
import com.mech_api.Api.service.CalculationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/calculations")
@RequiredArgsConstructor
@Tag(name = "Calculations", description = "Mechanical engineering formulas with unit and domain validation")
public class CalculationController {

    private final CalculationService calculationService;

    @PostMapping("/gear-stress")
    @Operation(summary = "Compute allowable gear stress (sigma) from input parameters")
    public GearStressResponse calculateGearStress(@Valid @RequestBody GearStressRequest request) {
        return calculationService.computeAllowableGearStress(request);
    }
}
