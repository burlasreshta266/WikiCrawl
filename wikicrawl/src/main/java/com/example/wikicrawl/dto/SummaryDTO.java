package com.example.wikicrawl.dto;

import com.example.wikicrawl.entities.Subpage;

import java.util.List;

public record SummaryDTO(
        int id,
        String title,
        int depth,
        String description,
        String link,
        String content,
        List<SubpageDTO> subpages
        ) {
}
