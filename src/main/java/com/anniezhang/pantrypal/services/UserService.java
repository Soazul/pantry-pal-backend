package com.anniezhang.pantrypal.services;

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

        public UserDto signup(UserInfoDto userInfoDto) {
            if (userRepository.findByUsername(userInfoDto.getUsername()).isPresent()) {
                throw new IllegalArgumentException("Username already exists.");
            } 
            User user = userMapper.toEntity(userInfoDto);
            userRepository.save(user);
            return userMapper.toDto(user);
        }

        public UserDto signin(UserInfoDto userInfoDto) {
            User user = userRepository.findByUsername(userInfoDto.getUsername()).orElse(null);
            if (!userInfoDto.getPassword().equals(user.getPassword())) {
                throw new IllegalArgumentException("Invalid credentials");
            }
            return userMapper.toDto(user);
        }
}
