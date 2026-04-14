package com.example.javaspringproject;

import com.example.javaspringproject.dto.JournalistDto;
import com.example.javaspringproject.entity.Journalist;
import com.example.javaspringproject.mapper.JournalistMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
@ActiveProfiles("test")
public class JournalistMapperTest {
    @Autowired
    private JournalistMapper journalistMapper;

    @Test
    void toDtoTest(){
        Journalist ent = new Journalist(1L,"name1","genre1");
        JournalistDto dto = journalistMapper.toDto(ent);
        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getFirstName());
        Assertions.assertNotNull(dto.getLastName());

        Assertions.assertEquals(ent.getId(),dto.getId());
        Assertions.assertEquals(ent.getFirstName(),dto.getFirstName());
        Assertions.assertEquals(ent.getLastName(),dto.getLastName());
    }
    @Test
    void toEntityTest(){
        JournalistDto dto = new JournalistDto(1L,"name1","genre1");
        Journalist ent = journalistMapper.toEntity(dto);
        Assertions.assertNotNull(ent);
        Assertions.assertNotNull(ent.getId());
        Assertions.assertNotNull(ent.getFirstName());
        Assertions.assertNotNull(ent.getLastName());

        Assertions.assertEquals(dto.getId(),ent.getId());
        Assertions.assertEquals(dto.getFirstName(),ent.getFirstName());
        Assertions.assertEquals(dto.getLastName(),ent.getLastName());
    }
    @Test
    void toDtoListTest(){
        List<Journalist> ents = new ArrayList<>();
        ents.add(new Journalist(1L,"name1","genre1"));
        ents.add(new Journalist(2L,"name2","genre2"));
        ents.add(new Journalist(3L,"name3","genre3"));

        List<JournalistDto> dtos = journalistMapper.toDtoList(ents);
        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0,dtos.size());
        Assertions.assertEquals(ents.size(),dtos.size());
        for(int i = 0;i<ents.size();i++){
            Journalist ent = ents.get(i);
            JournalistDto dto = journalistMapper.toDto(ent);
            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getFirstName());
            Assertions.assertNotNull(dto.getLastName());

            Assertions.assertEquals(ent.getId(),dto.getId());
            Assertions.assertEquals(ent.getFirstName(),dto.getFirstName());
            Assertions.assertEquals(ent.getLastName(),dto.getLastName());
        }
    }
}