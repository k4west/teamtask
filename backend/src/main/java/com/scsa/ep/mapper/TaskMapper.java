package com.scsa.ep.mapper;

import java.util.List;
import java.util.Optional;

import com.scsa.ep.vo.TaskVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface TaskMapper {
    List<TaskVo> findAll();

    List<TaskVo> findByClassId(@Param("classId") Long classId);

    Optional<TaskVo> findById(@Param("id") Long id);

    void insert(@Param("task") TaskVo task);

    void update(@Param("task") TaskVo task);

    void delete(@Param("id") Long id);
}
