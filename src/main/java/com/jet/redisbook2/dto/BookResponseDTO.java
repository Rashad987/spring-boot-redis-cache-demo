package com.jet.redisbook2.dto;

import com.jet.redisbook2.util.Genre;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookResponseDTO {
    private String title;
    private String author;
    private Genre genre;

}
