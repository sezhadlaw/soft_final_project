//package com.example.demo.service;
//
//import com.example.demo.entity.Role;
//import com.example.demo.entity.User;
//import com.example.demo.mapper.UserMapper;
//import com.example.demo.repository.UserRepository;
//import com.example.demo.service.impl.UserServiceImpl;
//import com.example.demo.dto.request.UserRequestDto;
//import com.example.demo.dto.response.UserResponseDto;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class UserServiceTest {
//
//    @Mock
//    private UserRepository userRepository;
//
//    @Mock
//    private UserMapper userMapper;
//
//    @Mock
//    private PasswordEncoder passwordEncoder;
//
//    @InjectMocks
//    private UserServiceImpl userService;
//
//    @Test
//    void getAllUsers_shouldReturnList() {
//        User user = new User();
//        user.setId(1L);
//        user.setEmail("admin@mail.com");
//        user.setRole(Role.ADMIN);
//
//        UserResponseDto dto = new UserResponseDto();
//        dto.setId(1L);
//        dto.setEmail("admin@mail.com");
//        dto.setRole(Role.ADMIN);
//
//        when(userRepository.findAll()).thenReturn(List.of(user));
//        when(userMapper.toDto(user)).thenReturn(dto);
//
//        List<UserResponseDto> result = userService.getAll();
//
//        assertThat(result).hasSize(1);
//        assertThat(result.get(0).getEmail()).isEqualTo("admin@mail.com");
//    }
//}
