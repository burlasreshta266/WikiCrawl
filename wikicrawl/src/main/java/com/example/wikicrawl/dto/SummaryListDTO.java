package com.example.wikicrawl.dto;

public record SummaryListDTO(
        int id,
        int depth,
        String title,
        String description,
        String link
) {
}
