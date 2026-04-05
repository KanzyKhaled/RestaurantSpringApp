package com.spring.boot.resturant.service.impl;

import com.spring.boot.resturant.dto.ChefDto;
import com.spring.boot.resturant.mapper.CategoryMapper;
import com.spring.boot.resturant.mapper.ChefMapper;
import com.spring.boot.resturant.model.Chef;
import com.spring.boot.resturant.repo.CategoryRepo;
import com.spring.boot.resturant.repo.ChefRepo;
import com.spring.boot.resturant.service.ChefService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChefServiceImpl implements ChefService {

    private final ChefRepo repository;
    private final ChefMapper mapper;

    @Autowired
    public ChefServiceImpl(ChefRepo repository, ChefMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }
    @Override
    public List<ChefDto> getALlChefs() {
        try{
            List<Chef> chefList = repository.findAllByOrderByNameAsc();
            if(chefList.isEmpty()){
                throw new SystemException("chefs.not.found");
            }
            return chefList.stream().map(mapper::toChefDto).toList();
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
