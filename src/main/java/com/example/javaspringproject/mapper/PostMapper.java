package com.example.javaspringproject.mapper;

import com.example.javaspringproject.dto.PostDto;
import com.example.javaspringproject.entity.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PostMapper {

    @Mapping(source = "journalist.id", target = "journalistId")
    PostDto toDto(Post post);

    @Mapping(source = "journalistId", target = "journalist.id")
    Post toEntity(PostDto dto);

    List<PostDto> toDtoList(List<Post> postList);
}