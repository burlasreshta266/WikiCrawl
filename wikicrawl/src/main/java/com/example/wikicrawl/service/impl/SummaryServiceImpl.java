package com.example.wikicrawl.service.impl;

import com.example.wikicrawl.dto.CrawlRequestDTO;
import com.example.wikicrawl.dto.PageInfo;
import com.example.wikicrawl.dto.SummaryDTO;
import com.example.wikicrawl.service.Crawler;
import com.example.wikicrawl.service.SummaryService;

import java.util.HashMap;
import java.util.Map;

@Service
public class SummaryServiceImpl implements SummaryService {

    @Autowired
    public Crawler crawler;

    @Override
    public SummaryDTO initiateCrawlAndGeneration(CrawlRequestDTO crawlRequestDTO, long userId){
        String mainUrl = crawlRequestDTO.link();
        int depth = crawlRequestDTO.depth();
        Map<String, PageInfo> pageInfoMap = ;
    }

}
