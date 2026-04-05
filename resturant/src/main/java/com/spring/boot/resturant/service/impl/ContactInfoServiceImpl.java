package com.spring.boot.resturant.service.impl;

import com.spring.boot.resturant.dto.ContactInfoDto;
import com.spring.boot.resturant.mapper.ContactInfoMapper;
import com.spring.boot.resturant.model.ContactInfo;
import com.spring.boot.resturant.repo.ContactInfoRepo;
import com.spring.boot.resturant.service.ContactInfoService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class ContactInfoServiceImpl implements ContactInfoService {
    private final ContactInfoRepo repository;
    private final ContactInfoMapper mapper;

    @Autowired
    public ContactInfoServiceImpl(ContactInfoRepo repository, ContactInfoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public ContactInfoDto createContactInfo(ContactInfoDto contactInfoDto) {
        try {
            if (Objects.nonNull(contactInfoDto.getId())) {
                throw new SystemException("id.must_be.null");
            }
            ContactInfo contactInfo = mapper.toContactInfo(contactInfoDto);
            ContactInfo saved = repository.save(contactInfo);
            return mapper.toContactInfoDto(saved);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
