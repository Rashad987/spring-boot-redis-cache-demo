package com.jet.redisbook2.mapper;
import org.springframework.stereotype.Component;
import com.jet.redisbook2.dao.entity.BookEntity;
import com.jet.redisbook2.dto.BookRequestDTO;
import com.jet.redisbook2.dto.BookResponseDTO;
import java.util.ArrayList;
import java.util.List;

@Component
public class BookMapper {

    public BookEntity toEntity(BookRequestDTO dto) {
        return BookEntity.builder()
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .genre(dto.getGenre())
                .build();
    }

    public BookResponseDTO toDto(BookEntity e) {
        return new BookResponseDTO(e.getTitle(), e.getAuthor(), e.getGenre());
    }

    public List<BookResponseDTO> toDtoList(List<BookEntity> listE) {
        var result = new ArrayList<BookResponseDTO>();
        for (BookEntity e : listE) {
            result.add(toDto(e));
        }
        return result;
    }
}
