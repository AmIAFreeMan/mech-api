package com.mech_api.Api.controller;

import com.mech_api.Api.dto.MaterialDtos.MaterialRequest;
import com.mech_api.Api.dto.MaterialDtos.MaterialResponse;
import com.mech_api.Api.service.MaterialService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/materials")
@RequiredArgsConstructor
@Tag(name = "Materials", description = "Standard mechanical material catalog")
public class MaterialController {

    private final MaterialService materialService;

    @GetMapping
    @Operation(summary = "List or filter standard mechanical materials")
    public List<MaterialResponse> listMaterials(@RequestParam(required = false) String category) {
        return materialService.listMaterials(category);
    }

    @GetMapping("/{code}")
    @Operation(summary = "Get a material by standard designation code (e.g., C40)")
    public MaterialResponse getMaterialByCode(@PathVariable String code) {
        return materialService.getByCode(code);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Add a new material to the catalog")
    public MaterialResponse createMaterial(@Valid @RequestBody MaterialRequest request) {
        return materialService.createMaterial(request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Delete a material by ID")
    public void deleteMaterial(@PathVariable Long id) {
        materialService.deleteMaterial(id);
    }
}