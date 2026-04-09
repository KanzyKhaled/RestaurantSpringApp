package com.spring.boot.resturant.mapper;

import com.spring.boot.resturant.dto.UserDto;
import com.spring.boot.resturant.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ProductMapper.class})
public interface UserMapper {
    @Mapping(target = "orders", ignore = true)
    UserDto toUserDto(User user);
    @Mapping(target = "orders", ignore = true)
    User toUser(UserDto dto);


}
