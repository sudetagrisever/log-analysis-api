package com.sude.ailogexplainer.controller;

import com.sude.ailogexplainer.dto.LogAnalyzeRequest;
import com.sude.ailogexplainer.dto.LogAnalyzeResponse;
import com.sude.ailogexplainer.dto.LogHistoryItem;
import com.sude.ailogexplainer.service.LogAnalysisService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Log Analysis",
        description = "Analyze raw logs and store analysis history"
)
@RestController
@RequestMapping("/logs")
public class LogController {

    private final LogAnalysisService service;

    public LogController(LogAnalysisService service) {
        this.service = service;
    }

    @Operation(
            summary = "Analyze raw logs",
            description = "Counts INFO/WARN/ERROR lines, detects patterns and calculates severity, then stores the result."
    )
    @PostMapping("/analyze")
    public LogAnalyzeResponse analyze(@Valid @RequestBody LogAnalyzeRequest request) {
        return service.analyzeAndSave(request);
    }

    @Operation(
            summary = "Get analysis history",
            description = "Returns last N analysis results sorted by creation time."
    )
    @GetMapping("/history")
    public List<LogHistoryItem> history(@RequestParam(defaultValue = "20") int limit) {
        return service.getHistory(limit);
    }
}