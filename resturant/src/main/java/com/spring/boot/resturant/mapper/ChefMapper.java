package com.spring.boot.resturant.mapper;


import com.spring.boot.resturant.dto.ChefDto;
import com.spring.boot.resturant.model.Chef;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChefMapper {
    ChefMapper CHEF_MAPPER = Mappers.getMapper(ChefMapper.class);
    Chef toChef(ChefDto categoryDto);
    ChefDto toChefDto (Chef chef);

    List<Chef> toChefList(List<ChefDto> chefDtoList);
    List<ChefDto> toChefDtoList(List<Chef> chefList);
}
