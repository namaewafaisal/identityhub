package com.studentid.identity_system.dto;

import com.studentid.identity_system.Platform;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardRequest {

    @Schema(description = "Platform (REQUIRED)", example = "LEETCODE")
    @NotNull
    private Platform platform;

    @Schema(description = "Department filter (optional)", example = "CSE")
    private String department;

    @Schema(description = "Year (1 to 4)", example = "3")
    @Min(1)
    @Max(4)
    private Integer year;

    @Schema(description = "Section filter (optional)", example = "B")
    private String section;
}