package com.scsa.ep.service;

import java.util.List;
import java.util.Optional;

import com.scsa.ep.dto.ClassDto;
import com.scsa.ep.mapper.ClassMapper;
import com.scsa.ep.vo.ClassVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ClassService {

    private final ClassMapper classMapper;

    public List<ClassDto> findAll() {
        return classMapper.findAll().stream().map(this::toDto).toList();
    }

    public Optional<ClassDto> findById(Long id) {
        return classMapper.findById(id).map(this::toDto);
    }

    @Transactional
    public void create(ClassDto dto) {
        classMapper.insert(toVo(dto));
    }

    @Transactional
    public boolean update(Long id, ClassDto dto) {
        if (classMapper.findById(id).isEmpty()) {
            return false;
        }
        ClassVo classVo = toVo(dto);
        classVo.setId(id);
        classMapper.update(classVo);
        return true;
    }

    @Transactional
    public boolean delete(Long id) {
        if (classMapper.findById(id).isEmpty()) {
            return false;
        }
        classMapper.delete(id);
        return true;
    }

    private ClassDto toDto(ClassVo classEntity) {
        return ClassDto.builder()
                .id(classEntity.getId())
                .name(classEntity.getName())
                .description(classEntity.getDescription())
                .build();
    }

    private ClassVo toVo(ClassDto dto) {
        return ClassVo.builder()
                .id(dto.getId())
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
    }
}
