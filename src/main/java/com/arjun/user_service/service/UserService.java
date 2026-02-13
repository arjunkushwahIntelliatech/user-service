package com.arjun.user_service.service;

import com.arjun.user_service.model.dto.UserRequestDto;
import com.arjun.user_service.model.dto.UserResponseDto;
//import feign.Response;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserService {

    ResponseEntity<UserResponseDto> register(UserRequestDto userRequestDto);
    ResponseEntity<UserResponseDto> update(UserRequestDto userRequestDto , Integer id);
    ResponseEntity<String> delete(Integer id);
    ResponseEntity<UserResponseDto> get(Integer id);
    ResponseEntity<List<UserResponseDto>> getAll();


    ResponseEntity<Boolean> isExists(Integer id);
}
