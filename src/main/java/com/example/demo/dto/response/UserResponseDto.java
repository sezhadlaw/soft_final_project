package com.example.demo.dto.response;

import com.example.demo.entity.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDto {
    private Long id;
    private String email;
    private String fullName;
    private Role role;
}

