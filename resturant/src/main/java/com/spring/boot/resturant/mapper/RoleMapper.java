package com.spring.boot.resturant.mapper;

import com.spring.boot.resturant.dto.RoleDto;
import com.spring.boot.resturant.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ProductMapper.class})
public interface RoleMapper {
//    @Mapping(target = "users", ignore = true)
    RoleDto toRoleDto(Role role);

    Role toRole(RoleDto dto);
}
