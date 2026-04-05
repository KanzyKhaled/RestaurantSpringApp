package com.spring.boot.resturant.mapper;

import com.spring.boot.resturant.dto.ContactInfoDto;
import com.spring.boot.resturant.model.ContactInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ContactInfoMapper {
    ContactInfoMapper CONTACT_INFO_MAPPER = Mappers.getMapper(ContactInfoMapper.class);
    @Mapping(source = "userId", target ="user.id")
    ContactInfo toContactInfo(ContactInfoDto contactInfoDto);

    @Mapping(source = "user.id", target ="userId")
    ContactInfoDto toContactInfoDto(ContactInfo contactInfo);
}
