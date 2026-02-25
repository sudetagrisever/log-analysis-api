package com.sude.ailogexplainer.dto;

import java.util.Map;

public record LogAnalyzeResponse(
        int totalLines,
        int errorCount,
        String severity,
        Map<String, Long> patternCounts
) {}