package com.anniezhang.pantrypal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.anniezhang.pantrypal.dtos.UserDto;
import com.anniezhang.pantrypal.dtos.UserInfoDto;
import com.anniezhang.pantrypal.entities.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    @Mapping(target = "id", ignore = true)
    User toEntity(UserInfoDto signupUser);
}
