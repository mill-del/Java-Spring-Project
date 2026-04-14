package com.example.javaspringproject.mapper;

import com.example.javaspringproject.dto.JournalistDto;
import com.example.javaspringproject.entity.Journalist;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface JournalistMapper {
    JournalistDto toDto(Journalist journalist);
    Journalist toEntity(JournalistDto dto);
    List<JournalistDto> toDtoList(List<Journalist> journalist);
}


