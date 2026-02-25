package com.sude.ailogexplainer.service;

import com.sude.ailogexplainer.dto.LogAnalyzeRequest;
import com.sude.ailogexplainer.dto.LogAnalyzeResponse;
import com.sude.ailogexplainer.dto.LogHistoryItem;
import com.sude.ailogexplainer.entity.LogAnalysis;
import com.sude.ailogexplainer.repository.LogAnalysisRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class LogAnalysisService {

    private final LogAnalysisRepository repository;

    private static final Map<String, Pattern> PATTERNS = new LinkedHashMap<>();
    static {
        PATTERNS.put("NullPointerException", Pattern.compile("NullPointerException", Pattern.CASE_INSENSITIVE));
        PATTERNS.put("Timeout", Pattern.compile("timeout", Pattern.CASE_INSENSITIVE));
        PATTERNS.put("Connection Refused", Pattern.compile("connection refused", Pattern.CASE_INSENSITIVE));
        PATTERNS.put("OutOfMemoryError", Pattern.compile("OutOfMemoryError", Pattern.CASE_INSENSITIVE));
        PATTERNS.put("SQL Error", Pattern.compile("\\bSQL\\b|SQLException", Pattern.CASE_INSENSITIVE));
    }

    public LogAnalysisService(LogAnalysisRepository repository) {
        this.repository = repository;
    }

    public LogAnalyzeResponse analyzeAndSave(LogAnalyzeRequest request) {
        String rawLog = request.getRawLog();
        String[] lines = rawLog.split("\\R");

        int total = 0, info = 0, warn = 0, error = 0;
        List<String> matched = new ArrayList<>();

        for (String line : lines) {
            if (line == null || line.trim().isEmpty()) continue;
            total++;

            String upper = line.toUpperCase(Locale.ROOT);
            if (upper.contains("ERROR")) error++;
            else if (upper.contains("WARN")) warn++;
            else if (upper.contains("INFO")) info++;

            for (var entry : PATTERNS.entrySet()) {
                if (entry.getValue().matcher(line).find()) matched.add(entry.getKey());
            }
        }

        Map<String, Long> patternCounts = matched.stream()
                .collect(Collectors.groupingBy(x -> x, LinkedHashMap::new, Collectors.counting()));

        String severity = calculateSeverity(error, warn);


        LogAnalysis entity = new LogAnalysis();
        entity.setRawLog(rawLog);
        entity.setTotalLines(total);
        entity.setInfoCount(info);
        entity.setWarnCount(warn);
        entity.setErrorCount(error);
        entity.setSeverity(severity);
        entity.setCreatedAt(Instant.now());
        repository.save(entity);

        return new LogAnalyzeResponse(total, error, severity, patternCounts);
    }

    public List<LogHistoryItem> getHistory(int limit) {

        int safeLimit = Math.min(Math.max(limit, 1), 100);

        return repository
                .findAll(PageRequest.of(0, safeLimit, Sort.by(Sort.Direction.DESC, "createdAt")))
                .getContent()
                .stream()
                .map(a -> new LogHistoryItem(
                        a.getId(),
                        a.getCreatedAt(),
                        a.getTotalLines(),
                        a.getInfoCount(),
                        a.getWarnCount(),
                        a.getErrorCount(),
                        a.getSeverity()
                ))
                .toList();
    }

    private String calculateSeverity(int error, int warn) {
        if (error >= 3) return "HIGH";
        if (error >= 1 || warn >= 3) return "MEDIUM";
        return "LOW";
    }
}