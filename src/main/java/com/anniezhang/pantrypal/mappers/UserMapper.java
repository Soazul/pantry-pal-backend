package com.anniezhang.pantrypal.mappers;

import org.mapstruct.Mapper;

import com.anniezhang.pantrypal.dtos.UserDto;
import com.anniezhang.pantrypal.dtos.UserInfoDto;
import com.anniezhang.pantrypal.entities.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(UserInfoDto signupUser);
}
