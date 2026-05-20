package com.example.wikicrawl.controller;

import com.example.wikicrawl.dto.CrawlRequestDTO;
import com.example.wikicrawl.dto.SummaryDTO;
import com.example.wikicrawl.dto.SummaryListDTO;
import com.example.wikicrawl.service.SummaryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/summaries")
@CrossOrigin("http://localhost:3000")
public class SummaryController {

    @Autowired
    private SummaryService summaryService;

    @PostMapping("/crawl")
    public ResponseEntity<SummaryDTO> generateSummary(@Valid @RequestBody CrawlRequestDTO crawlRequestDTO){
        long userId = 1L;
        SummaryDTO response = summaryService.initiateCrawlAndGeneration(crawlRequestDTO, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<SummaryListDTO>> getSummarries(){
        long userId = 1L;
        List<SummaryListDTO> response = summaryService.getUserSummaries(userId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SummaryDTO> getSummary(@PathVariable int id){
        long userId = 1L;
        SummaryDTO response = summaryService.getSummary(id, userId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSummary(@PathVariable int id){
        long userId = 1L;
        summaryService.deleteSummary(id, userId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
}
