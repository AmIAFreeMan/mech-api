package com.mech_api.Api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;
import java.util.Map;

public class ProjectDtos {
    public record CreateProjectRequest(
            @NotBlank String projectName,
            String description,
            String materialCode,
            @NotNull Map<String, Object> inputParameters,
            @NotNull Map<String, Object> computedResults
    ) {}

    public record ProjectResponse(
            Long id,
            String projectName,
            String description,
            String materialCode,
            Map<String, Object> inputParameters,
            Map<String, Object> computedResults,
            OffsetDateTime createdAt
    ) {}
}
