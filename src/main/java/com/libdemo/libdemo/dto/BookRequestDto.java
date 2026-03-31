package com.libdemo.libdemo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


    @Data
    public class BookRequestDto {
        @NotBlank(message = "Title is required")
        String title;
        @NotNull(message = "Author ID is required")
        Long author_id;



}
