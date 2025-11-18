package com.scsa.ep.service;

import java.util.List;
import java.util.Optional;

import com.scsa.ep.dto.UserDto;
import com.scsa.ep.mapper.UserMapper;
import com.scsa.ep.vo.UserVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;

    public List<UserDto> findAll() {
        return userMapper.findAll().stream().map(this::toDto).toList();
    }

    public Optional<UserDto> findById(Long id) {
        return userMapper.findById(id).map(this::toDto);
    }

    @Transactional
    public void create(UserDto dto) {
        userMapper.insert(toVo(dto));
    }

    @Transactional
    public boolean update(Long id, UserDto dto) {
        if (userMapper.findById(id).isEmpty()) {
            return false;
        }
        UserVo userVo = toVo(dto);
        userVo.setId(id);
        userMapper.update(userVo);
        return true;
    }

    @Transactional
    public boolean delete(Long id) {
        if (userMapper.findById(id).isEmpty()) {
            return false;
        }
        userMapper.delete(id);
        return true;
    }

    private UserDto toDto(UserVo user) {
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .password(user.getPassword())
                .name(user.getName())
                .role(user.getRole())
                .classId(user.getClassId())
                .build();
    }

    private UserVo toVo(UserDto dto) {
        return UserVo.builder()
                .id(dto.getId())
                .username(dto.getUsername())
                .password(dto.getPassword())
                .name(dto.getName())
                .role(dto.getRole())
                .classId(dto.getClassId())
                .build();
    }
}
