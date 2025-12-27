package com.example.demo.service;

import com.example.demo.dto.request.UserRequestDto;
import com.example.demo.dto.response.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto create(UserRequestDto dto);

    UserResponseDto getById(Long id);

    List<UserResponseDto> getAll();

    void delete(Long id);
}

