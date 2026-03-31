package com.libdemo.libdemo.dto;

import lombok.Data;

@Data
public class BookResponseDto {
    Long book_id;
    String title;
    AuthorSummary author;
    @Data
    public static class AuthorSummary{
        Long author_id;
        String name;

    }
}