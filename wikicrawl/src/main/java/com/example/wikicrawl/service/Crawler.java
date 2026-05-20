package com.example.wikicrawl.service;

import com.example.wikicrawl.dto.PageInfo;

import java.util.List;
import java.util.Map;
import java.util.Queue;

public interface Crawler {

    Map<String, PageInfo> getAllContent(String mainUrl, int depth);

    Queue<String> extractLinkAndContent(Map<String, PageInfo> results, Queue<String> links, int d);
}
