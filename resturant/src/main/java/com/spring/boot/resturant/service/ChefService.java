package com.spring.boot.resturant.service;

import com.spring.boot.resturant.dto.ChefDto;

import java.util.List;

public interface ChefService {
    //Select
    List<ChefDto> getALlChefs();
}
