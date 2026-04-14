package com.example.javaspringproject.service;

import com.example.javaspringproject.dto.PostDto;
import com.example.javaspringproject.entity.Post;
import com.example.javaspringproject.mapper.PostMapper;
import com.example.javaspringproject.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final PostMapper postMapper;

    public List<PostDto> getAll() {
        return postMapper.toDtoList(postRepository.findAll());
    }
    public PostDto getById(Long id) {
        Post post = postRepository.findById(id).orElse(null);
        if (post == null) return null;
        return postMapper.toDto(post);
    }
    public PostDto addPost(PostDto postDto) {
        Post post = postMapper.toEntity(postDto);
        Post saved = postRepository.save(post);
        return postMapper.toDto(saved);
    }

    public PostDto updatePost(Long id, PostDto postDto) {
        Post post = postRepository.findById(id).orElse(null);
        if (post == null) return null;
        Post update = postMapper.toEntity(postDto);
        post.setTitle(update.getTitle());
        post.setContent(update.getContent());
        return postMapper.toDto(postRepository.save(post));
    }

    public Boolean deletePost(Long id) {
        postRepository.deleteById(id);
        Post post = postRepository.findById(id).orElse(null);
        return post == null;
    }
}

