package com.example.javaspringproject.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class PostDto {
    private Long id;
    private String title;
    private String content;
    private Long journalistId;
}


