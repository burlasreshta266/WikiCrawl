package com.example.wikicrawl.service;

import com.example.wikicrawl.dto.CrawlRequestDTO;
import com.example.wikicrawl.dto.SummaryDTO;
import com.example.wikicrawl.dto.SummaryListDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SummaryService {

    SummaryDTO initiateCrawlAndGeneration(CrawlRequestDTO crawlRequestDTO, long userId);

    List<SummaryListDTO> getUserSummaries(long userId);

    SummaryDTO getSummary(int summaryId, long userId);

    void deleteSummary(int summaryId, long userId);
}
