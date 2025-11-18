package com.scsa.ep.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskDto {
    private Long id;

    @NotNull
    private Long classId;

    @NotBlank
    private String title;

    private String description;

    @NotBlank
    private String status;

    private LocalDate dueDate;
}
