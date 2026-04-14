package com.example.javaspringproject.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class JournalistDto {
    private Long id;
    private String firstName;
    private String lastName;
}



