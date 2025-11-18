package com.scsa.ep.mapper;

import java.util.List;
import java.util.Optional;

import com.scsa.ep.vo.UserVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    List<UserVo> findAll();

    Optional<UserVo> findById(@Param("id") Long id);

    void insert(@Param("user") UserVo user);

    void update(@Param("user") UserVo user);

    void delete(@Param("id") Long id);
}
