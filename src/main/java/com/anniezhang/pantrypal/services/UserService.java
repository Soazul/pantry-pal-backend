package com.anniezhang.pantrypal.services;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.anniezhang.pantrypal.dtos.UserInfoDto;
import com.anniezhang.pantrypal.dtos.UserDto;
import com.anniezhang.pantrypal.entities.User;
import com.anniezhang.pantrypal.mappers.UserMapper;
import com.anniezhang.pantrypal.repositories.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public ResponseEntity<UserDto> signup(UserInfoDto userInfo) {
        User user = userMapper.toEntity(userInfo);
        userRepository.save(user);
        UserDto userDto = userMapper.toDto(user);
        return ResponseEntity.ok(userDto);
    }

    public ResponseEntity<UserDto> signin(UserInfoDto userInfo) {
        User user = userRepository.findByUsername(userInfo.getUsername());
        if(user != null && userInfo.getPassword().equals(user.getPassword())) {
            UserDto userDto = userMapper.toDto(user);
            return ResponseEntity.ok(userDto);
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }
}
