package com.example.javaspringproject;

import com.example.javaspringproject.dto.PostDto;
import com.example.javaspringproject.entity.Journalist;
import com.example.javaspringproject.entity.Post;
import com.example.javaspringproject.mapper.PostMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
@ActiveProfiles("test")
public class PostMapperTest {

    @Autowired
    private PostMapper postMapper;

    @Test
    void toDtoTest() {
        Journalist journalist = new Journalist(1L, "name1", "mail1@gmail.com");
        Post ent = new Post(1L, "title1", "content1", journalist);
        PostDto dto = postMapper.toDto(ent);

        Assertions.assertNotNull(dto);
        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getTitle());
        Assertions.assertNotNull(dto.getContent());
        Assertions.assertNotNull(dto.getJournalistId());

        Assertions.assertEquals(ent.getId(), dto.getId());
        Assertions.assertEquals(ent.getTitle(), dto.getTitle());
        Assertions.assertEquals(ent.getContent(), dto.getContent());
        Assertions.assertEquals(ent.getJournalist().getId(), dto.getJournalistId());
    }

    @Test
    void toEntityTest() {
        PostDto dto = new PostDto(1L, "title1", "content1", 1L);
        Post ent = postMapper.toEntity(dto);

        Assertions.assertNotNull(ent);
        Assertions.assertNotNull(ent.getId());
        Assertions.assertNotNull(ent.getTitle());
        Assertions.assertNotNull(ent.getContent());

        Assertions.assertEquals(dto.getId(), ent.getId());
        Assertions.assertEquals(dto.getTitle(), ent.getTitle());
        Assertions.assertEquals(dto.getContent(), ent.getContent());
    }

    @Test
    void toDtoListTest() {
        Journalist journalist = new Journalist(1L, "name1", "mail1@gmail.com");
        List<Post> ents = new ArrayList<>();
        ents.add(new Post(1L, "title1", "content1", journalist));
        ents.add(new Post(2L, "title2", "content2", journalist));
        ents.add(new Post(3L, "title3", "content3", journalist));

        List<PostDto> dtos = postMapper.toDtoList(ents);

        Assertions.assertNotNull(dtos);
        Assertions.assertNotEquals(0, dtos.size());
        Assertions.assertEquals(ents.size(), dtos.size());

        for (int i = 0; i < ents.size(); i++) {
            Post ent = ents.get(i);
            PostDto dto = postMapper.toDto(ent);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getTitle());
            Assertions.assertNotNull(dto.getContent());
            Assertions.assertNotNull(dto.getJournalistId());

            Assertions.assertEquals(ent.getId(), dto.getId());
            Assertions.assertEquals(ent.getTitle(), dto.getTitle());
            Assertions.assertEquals(ent.getContent(), dto.getContent());
            Assertions.assertEquals(ent.getJournalist().getId(), dto.getJournalistId());
        }
    }
}