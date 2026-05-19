package com.example.wikicrawl.mapper;

import com.example.wikicrawl.dto.SubpageDTO;
import com.example.wikicrawl.dto.SummaryDTO;
import com.example.wikicrawl.entities.Subpage;
import com.example.wikicrawl.entities.Summary;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SummaryMapper {

    public SummaryDTO toSummaryDTO(Summary summary) {

        List<Subpage> subpages = summary.getSubpages();
        List<SubpageDTO> subpagesDTO = new ArrayList<>();
        for (Subpage subpage : subpages) {
            subpagesDTO.add(toSubpageDTO(subpage));
        }

        return new SummaryDTO(
                summary.getId(),
                summary.getTitle(),
                summary.getDepth(),
                summary.getDescription(),
                summary.getLink(),
                summary.getContent(),
                subpagesDTO
        );
    }

    public SubpageDTO toSubpageDTO(Subpage subpage) {
        return new SubpageDTO(
                subpage.getId(),
                subpage.getTitle(),
                subpage.getLink(),
                subpage.getDescription()
        );
    }
}
