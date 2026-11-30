package com.mech_api.Api.repository;

import com.mech_api.Api.model.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MaterialRepository extends JpaRepository<Material, Long> {
    Optional<Material> findByCodeIgnoreCase(String code);
    List<Material> findByCategoryIgnoreCase(String category);
}
