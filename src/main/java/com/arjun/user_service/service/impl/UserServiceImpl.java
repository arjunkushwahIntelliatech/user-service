package com.arjun.user_service.service.impl;

import com.arjun.user_service.dao.UserRepository;
import com.arjun.user_service.model.dto.UserRequestDto;
import com.arjun.user_service.model.dto.UserResponseDto;
import com.arjun.user_service.model.entity.User;
import com.arjun.user_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;

    }

    @Override
    public ResponseEntity<UserResponseDto> register(UserRequestDto userRequestDto) {

        User user = new User();
        user.setName(userRequestDto.getName());
        user.setEmail(userRequestDto.getEmail());
        user.setAge(userRequestDto.getAge());
        user.setPassword(userRequestDto.getPassword());
        userRepository.save(user);
        return new ResponseEntity<>(userToDto(user),HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<UserResponseDto> update(UserRequestDto userRequestDto, Integer id) {
        Optional<User> user = userRepository.findById(id);
        if(user.isEmpty())
        {
            return new ResponseEntity<>( null , HttpStatus.NOT_FOUND);
        }
        user.get().setName(userRequestDto.getName());
        user.get().setEmail(userRequestDto.getEmail());
        user.get().setAge(userRequestDto.getAge());
        user.get().setPassword(userRequestDto.getPassword());
        userRepository.save(user.get());
        return new ResponseEntity<>(userToDto(user.orElse(null)),HttpStatus.OK);
    }

    @Override
    public ResponseEntity<String> delete(Integer id) {
        Optional<User> user = userRepository.findById(id);

       if(user.isPresent())
       {
           userRepository.delete(user.get());
           return new ResponseEntity<>( "User Deleted With this Id : "+id, HttpStatus.NO_CONTENT);
       }

        return new ResponseEntity<>( "User not found with this Id : "+id, HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<UserResponseDto> get(Integer id) {
        Optional<User> user = userRepository.findById(id);
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto = userToDto(user.get());

        return new ResponseEntity<>(userResponseDto , HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<UserResponseDto>> getAll() {

        List<User> userList = userRepository.findAll();
        List<UserResponseDto> list = new ArrayList<>();

        for(User u : userList)
        {
            list.add(userToDto(u));
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    public static UserResponseDto userToDto(User user)
    {
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setAge(user.getAge());
        userResponseDto.setId(user.getId());
        userResponseDto.setName(user.getName());
        userResponseDto.setEmail(user.getEmail());
        userResponseDto.setPassword(user.getPassword());
        return  userResponseDto;
    }

    @Override
    public ResponseEntity<Boolean> isExists(Integer id) {
        Boolean exists = userRepository.existsById(id);
        return  new ResponseEntity<>(exists, HttpStatus.OK);
    }
}
