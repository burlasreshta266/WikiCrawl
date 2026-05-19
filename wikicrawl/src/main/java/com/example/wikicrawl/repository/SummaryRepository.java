package com.example.wikicrawl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.wikicrawl.entities.Summary;

import java.util.List;

public interface SummaryRepository extends JpaRepository<Summary, Integer> {
    List<Summary> findByUserUserId(Integer userId);
}
