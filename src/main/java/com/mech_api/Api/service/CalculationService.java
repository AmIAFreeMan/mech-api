package com.mech_api.Api.service;

import com.mech_api.Api.dto.CalculationDtos.GearStressRequest;
import com.mech_api.Api.dto.CalculationDtos.GearStressResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CalculationService {

    public GearStressResponse computeAllowableGearStress(GearStressRequest req) {
        double sigma0 = req.rm() / req.gr();
        double velocityFactor = req.factorA() / (req.factorA() + req.velocityV());
        double sigma = sigma0 * velocityFactor;

        return new GearStressResponse(
                round(sigma),
                round(sigma0),
                round(velocityFactor),
                "MPa (N/mm^2)",
                "Manuale di Meccanica (Barth formula): sigma = (Rm / gr) * (A / (A + V))"
        );
    }

    private double round(double value) {
        return BigDecimal.valueOf(value).setScale(4, RoundingMode.HALF_UP).doubleValue();
    }
}