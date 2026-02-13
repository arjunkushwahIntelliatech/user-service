package com.arjun.user_service.controller;

import com.arjun.user_service.model.dto.UserRequestDto;
import com.arjun.user_service.model.dto.UserResponseDto;
import com.arjun.user_service.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private UserService userService;

    public  UserController(UserService userService)
    {
        this.userService = userService;
    }

    @GetMapping("/")
    public ResponseEntity<List<UserResponseDto>> getAll()
    {
       return userService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> get(@PathVariable Integer id)
    {
        return userService.get(id);
    }

    @PostMapping("/create")
    public ResponseEntity<UserResponseDto> create(@RequestBody  UserRequestDto userRequestDto)
    {
        return userService.register(userRequestDto);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<UserResponseDto> update(@RequestBody UserRequestDto userBody , @PathVariable Integer id)
    {
        return userService.update(userBody,id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id)
    {
        return userService.delete(id);
    }

    @GetMapping("/check/{id}")
    public ResponseEntity<Boolean> isExists(@PathVariable Integer id)
    {
        return userService.isExists(id);
    }

}
