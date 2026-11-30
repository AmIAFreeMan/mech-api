package com.mech_api.Api.controller;

import com.mech_api.Api.dto.ProjectDtos.CreateProjectRequest;
import com.mech_api.Api.dto.ProjectDtos.ProjectResponse;
import com.mech_api.Api.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Projects", description = "Persistent user calculation assemblies")
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Save a calculation assembly to a user workspace")
    public ProjectResponse saveProject(Authentication authentication,
                                       @Valid @RequestBody CreateProjectRequest request) {
        return projectService.saveProject(authentication.getName(), request);
    }

    @GetMapping
    @Operation(summary = "Retrieve saved user calculation projects")
    public List<ProjectResponse> getUserProjects(Authentication authentication) {
        return projectService.getUserProjects(authentication.getName());
    }
}