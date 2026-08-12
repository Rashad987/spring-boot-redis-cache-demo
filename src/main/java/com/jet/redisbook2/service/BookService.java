package com.jet.redisbook2.service;

import com.jet.redisbook2.dao.repository.BookRepository;
import com.jet.redisbook2.dto.BookRequestDTO;
import com.jet.redisbook2.dto.BookResponseDTO;
import com.jet.redisbook2.mapper.BookMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {
    private final BookRepository repository;
    private final BookMapper mapper;
    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;
    private static final String BOOK_KEY = "BOOK:";
    private static final String BOOK_LIST = "Book_List";

    public void addBook(BookRequestDTO dto) {
        var e = mapper.toEntity(dto);
        var result = repository.save(e);
        redisTemplate.opsForValue().set(BOOK_KEY + result.getId(), dto);
        redisTemplate.delete(BOOK_LIST);
    }

    public BookResponseDTO getBook(Long id) {
        log.info("get book request received, id: {}", id);
        var redisResult = redisTemplate.opsForValue().get(BOOK_KEY + id);
        if (redisResult != null) {
            log.info("book found in redis, id:{}", id);
            return objectMapper.convertValue(redisResult, BookResponseDTO.class);
        }
        var e = repository.findById(id).orElseThrow(() -> new RuntimeException("not found"));
        var dto = mapper.toDto(e);
        redisTemplate.opsForValue().set(BOOK_KEY + e.getId(), dto);
        return dto;
    }

    public List<BookResponseDTO> getBooks() {
        var redisResult = redisTemplate.opsForValue().get(BOOK_LIST);
        if (redisResult != null) {
            log.info("books found in redis");
            return objectMapper.convertValue(redisResult, new TypeReference<>() {});
        }
        var listE = repository.findAll();
        var result = mapper.toDtoList(listE);
        redisTemplate.opsForValue().set(BOOK_LIST, result);
        return result;
    }
}