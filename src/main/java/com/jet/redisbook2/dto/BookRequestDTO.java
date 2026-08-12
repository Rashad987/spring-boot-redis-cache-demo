package com.jet.redisbook2.dto;

import com.jet.redisbook2.util.Genre;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
@Builder
public class BookRequestDTO {
    private String title;
    private String author;
    private Genre genre;
}
