package com.example.javaspringproject.service;


import com.example.javaspringproject.dto.JournalistDto;
import com.example.javaspringproject.entity.Journalist;
import com.example.javaspringproject.mapper.JournalistMapper;
import com.example.javaspringproject.repository.JournalistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JournalistService {

    private final JournalistRepository journalistRepository;
    private final JournalistMapper journalistMapper;

    public List<JournalistDto> getAll() {
        return journalistMapper.toDtoList(journalistRepository.findAll());
    }
    public JournalistDto getById(Long id) {
        Journalist journalist = journalistRepository.findById(id).orElse(null);
        if (journalist == null) return null;
        return journalistMapper.toDto(journalist);
    }
    public JournalistDto addJournalist(JournalistDto journalistDto) {
        Journalist journalist = journalistMapper.toEntity(journalistDto);
        Journalist saved = journalistRepository.save(journalist);
        return journalistMapper.toDto(saved);
    }

    public JournalistDto updateJournalist(Long id, JournalistDto journalistDto) {
        Journalist journalist = journalistRepository.findById(id).orElse(null);
        if (journalist == null) return null;
        Journalist update = journalistMapper.toEntity(journalistDto);
        journalist.setFirstName(update.getFirstName());
        journalist.setLastName(update.getLastName());
        return journalistMapper.toDto(journalistRepository.save(journalist));
    }

    public Boolean deleteJournalist(Long id) {
        journalistRepository.deleteById(id);
        Journalist journalist = journalistRepository.findById(id).orElse(null);
        return journalist == null;
    }
}

