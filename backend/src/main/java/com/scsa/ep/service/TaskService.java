package com.scsa.ep.service;

import java.util.List;
import java.util.Optional;

import com.scsa.ep.dto.TaskDto;
import com.scsa.ep.mapper.TaskMapper;
import com.scsa.ep.vo.TaskVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskMapper taskMapper;

    public List<TaskDto> findAll() {
        return taskMapper.findAll().stream().map(this::toDto).toList();
    }

    public List<TaskDto> findByClassId(Long classId) {
        return taskMapper.findByClassId(classId).stream().map(this::toDto).toList();
    }

    public Optional<TaskDto> findById(Long id) {
        return taskMapper.findById(id).map(this::toDto);
    }

    @Transactional
    public void create(TaskDto dto) {
        taskMapper.insert(toVo(dto));
    }

    @Transactional
    public boolean update(Long id, TaskDto dto) {
        if (taskMapper.findById(id).isEmpty()) {
            return false;
        }
        TaskVo task = toVo(dto);
        task.setId(id);
        taskMapper.update(task);
        return true;
    }

    @Transactional
    public boolean delete(Long id) {
        if (taskMapper.findById(id).isEmpty()) {
            return false;
        }
        taskMapper.delete(id);
        return true;
    }

    private TaskDto toDto(TaskVo task) {
        return TaskDto.builder()
                .id(task.getId())
                .classId(task.getClassId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .dueDate(task.getDueDate())
                .build();
    }

    private TaskVo toVo(TaskDto dto) {
        return TaskVo.builder()
                .id(dto.getId())
                .classId(dto.getClassId())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(dto.getStatus())
                .dueDate(dto.getDueDate())
                .build();
    }
}
