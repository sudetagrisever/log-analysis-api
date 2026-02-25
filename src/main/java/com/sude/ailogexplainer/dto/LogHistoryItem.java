package com.sude.ailogexplainer.dto;

import java.time.Instant;

public class LogHistoryItem {

    private Long id;
    private Instant createdAt;
    private int totalLines;
    private int infoCount;
    private int warnCount;
    private int errorCount;
    private String severity;

    public LogHistoryItem(Long id,
                          Instant createdAt,
                          int totalLines,
                          int infoCount,
                          int warnCount,
                          int errorCount,
                          String severity) {
        this.id = id;
        this.createdAt = createdAt;
        this.totalLines = totalLines;
        this.infoCount = infoCount;
        this.warnCount = warnCount;
        this.errorCount = errorCount;
        this.severity = severity;
    }

    public Long getId() {
        return id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public int getTotalLines() {
        return totalLines;
    }

    public int getInfoCount() {
        return infoCount;
    }

    public int getWarnCount() {
        return warnCount;
    }

    public int getErrorCount() {
        return errorCount;
    }

    public String getSeverity() {
        return severity;
    }
}