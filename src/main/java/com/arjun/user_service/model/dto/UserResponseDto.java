package com.arjun.user_service.model.dto;

import lombok.Data;

import java.util.List;
@Data
public class UserResponseDto {
    private Integer id;
    private String name;
    private String password;
    private Integer age;
    private String email;
}
