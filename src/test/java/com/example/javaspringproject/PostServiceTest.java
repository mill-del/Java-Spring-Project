package com.example.javaspringproject;

import com.example.javaspringproject.dto.PostDto;
import com.example.javaspringproject.service.PostService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Random;

@SpringBootTest
@ActiveProfiles("test")
public class PostServiceTest {

    @Autowired
    private PostService postService;

    @Test
    void getAllTest() {
        List<PostDto> postDtos = postService.getAll();
        Assertions.assertNotNull(postDtos);
        Assertions.assertNotEquals(0, postDtos.size());

        for (PostDto postDto : postDtos) {
            Assertions.assertNotNull(postDto);
            Assertions.assertNotNull(postDto.getId());
            Assertions.assertNotNull(postDto.getTitle());
            Assertions.assertNotNull(postDto.getContent());
        }
    }

    @Test
    void getByIdTest() {
        List<PostDto> allPosts = postService.getAll();
        if (allPosts.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allPosts.size());
        Long someId = allPosts.get(randomIndex).getId();

        PostDto postDto = postService.getById(someId);
        Assertions.assertNotNull(postDto);
        Assertions.assertEquals(someId, postDto.getId());
        Assertions.assertNotNull(postDto.getTitle());
        Assertions.assertNotNull(postDto.getContent());

        PostDto nonExistent = postService.getById(-1L);
        Assertions.assertNull(nonExistent);
    }

    @Test
    void addPostTest() {
        PostDto postDto = new PostDto();
        postDto.setTitle("Example title");
        postDto.setContent("Example content");
        postDto.setJournalistId(1L);

        PostDto createdPost = postService.addPost(postDto);

        Assertions.assertNotNull(createdPost);
        Assertions.assertNotNull(createdPost.getId());
        Assertions.assertEquals(postDto.getTitle(), createdPost.getTitle());
        Assertions.assertEquals(postDto.getContent(), createdPost.getContent());

        PostDto getPost = postService.getById(createdPost.getId());
        Assertions.assertNotNull(getPost);
        Assertions.assertEquals(createdPost.getId(), getPost.getId());
        Assertions.assertEquals(createdPost.getTitle(), getPost.getTitle());
        Assertions.assertEquals(createdPost.getContent(), getPost.getContent());
    }

    @Test
    void updatePostTest() {
        List<PostDto> allPosts = postService.getAll();
        if (allPosts.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allPosts.size());
        Long someId = allPosts.get(randomIndex).getId();

        PostDto postDto = new PostDto();
        postDto.setTitle("Updated title");
        postDto.setContent("Updated content");

        PostDto updatedPost = postService.updatePost(someId, postDto);
        Assertions.assertNotNull(updatedPost);
        Assertions.assertEquals(someId, updatedPost.getId());
        Assertions.assertEquals(postDto.getTitle(), updatedPost.getTitle());
        Assertions.assertEquals(postDto.getContent(), updatedPost.getContent());

        PostDto checkPost = postService.getById(someId);
        Assertions.assertNotNull(checkPost);
        Assertions.assertEquals(updatedPost.getId(), checkPost.getId());
        Assertions.assertEquals(updatedPost.getTitle(), checkPost.getTitle());
        Assertions.assertEquals(updatedPost.getContent(), checkPost.getContent());
    }

    @Test
    void deletePostTest() {
        List<PostDto> allPosts = postService.getAll();
        if (allPosts.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allPosts.size());
        Long someId = allPosts.get(randomIndex).getId();

        Boolean result = postService.deletePost(someId);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result);

        PostDto postDto = postService.getById(someId);
        Assertions.assertNull(postDto);
    }
}