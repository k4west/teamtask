package com.scsa.ep.mapper;

import java.util.List;
import java.util.Optional;

import com.scsa.ep.vo.ClassVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ClassMapper {
    List<ClassVo> findAll();

    Optional<ClassVo> findById(@Param("id") Long id);

    void insert(@Param("classEntity") ClassVo classEntity);

    void update(@Param("classEntity") ClassVo classEntity);

    void delete(@Param("id") Long id);
}
