package com.example.devassist.service.ai;

import java.util.List;

import com.example.devassist.dto.CitationDto;

public record RetrievedContext(
        List<CitationDto> citations,
        String contextText) {
}