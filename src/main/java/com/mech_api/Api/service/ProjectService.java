package com.mech_api.Api.service;

import com.mech_api.Api.dto.ProjectDtos.CreateProjectRequest;
import com.mech_api.Api.dto.ProjectDtos.ProjectResponse;
import com.mech_api.Api.model.Material;
import com.mech_api.Api.model.Project;
import com.mech_api.Api.model.User;
import com.mech_api.Api.repository.MaterialRepository;
import com.mech_api.Api.repository.ProjectRepository;
import com.mech_api.Api.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final MaterialRepository materialRepository;

    @Transactional
    public ProjectResponse saveProject(String userEmail, CreateProjectRequest req) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new EntityNotFoundException("Authenticated user not found"));

        Material material = null;
        if (req.materialCode() != null && !req.materialCode().isBlank()) {
            material = materialRepository.findByCodeIgnoreCase(req.materialCode())
                    .orElseThrow(() -> new EntityNotFoundException("Material not found: " + req.materialCode()));
        }

        Project project = Project.builder()
                .user(user)
                .projectName(req.projectName())
                .description(req.description())
                .material(material)
                .inputParameters(req.inputParameters())
                .computedResults(req.computedResults())
                .build();

        return toResponse(projectRepository.save(project));
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> getUserProjects(String userEmail) {
        return projectRepository.findByUserEmailOrderByCreatedAtDesc(userEmail)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ProjectResponse toResponse(Project p) {
        return new ProjectResponse(
                p.getId(),
                p.getProjectName(),
                p.getDescription(),
                p.getMaterial() != null ? p.getMaterial().getCode() : null,
                p.getInputParameters(),
                p.getComputedResults(),
                p.getCreatedAt()
        );
    }
}
