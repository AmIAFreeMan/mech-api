package com.mech_api.Api.service;

import com.mech_api.Api.dto.MaterialDtos.MaterialRequest;
import com.mech_api.Api.dto.MaterialDtos.MaterialResponse;
import com.mech_api.Api.model.Material;
import com.mech_api.Api.repository.MaterialRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaterialService {

    private final MaterialRepository materialRepository;

    @Transactional(readOnly = true)
    public List<MaterialResponse> listMaterials(String category) {
        List<Material> materials = (category != null && !category.isBlank())
                ? materialRepository.findByCategoryIgnoreCase(category)
                : materialRepository.findAll();

        return materials.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public MaterialResponse getByCode(String code) {
        Material m = materialRepository.findByCodeIgnoreCase(code)
                .orElseThrow(() -> new EntityNotFoundException("Material not found: " + code));
        return toResponse(m);
    }

    @Transactional
    public MaterialResponse createMaterial(MaterialRequest req) {
        Material material = Material.builder()
                .code(req.code().toUpperCase())
                .name(req.name())
                .category(req.category())
                .tensileStrengthRm(req.tensileStrengthRm())
                .yieldStrengthRp02(req.yieldStrengthRp02())
                .density(req.density())
                .build();
        return toResponse(materialRepository.save(material));
    }

    @Transactional
    public void deleteMaterial(Long id) {
        if (!materialRepository.existsById(id)) {
            throw new EntityNotFoundException("Material not found with id: " + id);
        }
        materialRepository.deleteById(id);
    }

    private MaterialResponse toResponse(Material m) {
        return new MaterialResponse(
                m.getId(),
                m.getCode(),
                m.getName(),
                m.getCategory(),
                m.getTensileStrengthRm(),
                m.getYieldStrengthRp02(),
                m.getDensity(),
                "MPa",
                "kg/m^3"
        );
    }
}