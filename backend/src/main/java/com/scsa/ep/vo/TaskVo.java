package com.scsa.ep.vo;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskVo {
    private Long id;
    private Long classId;
    private String title;
    private String description;
    private String status;
    private LocalDate dueDate;
}
