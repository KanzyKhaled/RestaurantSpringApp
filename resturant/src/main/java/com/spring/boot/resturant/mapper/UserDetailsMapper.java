package com.spring.boot.resturant.mapper;


import com.spring.boot.resturant.dto.UserDetailsDto;
import com.spring.boot.resturant.model.UserDetails;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserDetailsMapper {
    @Mapping(source = "user.id", target ="userId")
    UserDetailsDto toUserDetailsDto(UserDetails entity);

    @Mapping(source = "userId", target = "user.id")
    UserDetails toUserDetails(UserDetailsDto dto);
}
