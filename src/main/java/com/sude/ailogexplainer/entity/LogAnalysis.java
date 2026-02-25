package com.sude.ailogexplainer.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "log_analysis")
public class LogAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    @Column(nullable = false)
    private String rawLog;

    @Column(nullable = false)
    private int totalLines;

    @Column(nullable = false)
    private int infoCount;

    @Column(nullable = false)
    private int warnCount;

    @Column(nullable = false)
    private int errorCount;

    @Column(nullable = false)
    private String severity;

    @Column(nullable = false)
    private Instant createdAt;

    public LogAnalysis() {}

    // GETTERS
    public Long getId() { return id; }
    public String getRawLog() { return rawLog; }
    public int getTotalLines() { return totalLines; }
    public int getInfoCount() { return infoCount; }
    public int getWarnCount() { return warnCount; }
    public int getErrorCount() { return errorCount; }
    public String getSeverity() { return severity; }
    public Instant getCreatedAt() { return createdAt; }

    // SETTERS
    public void setRawLog(String rawLog) { this.rawLog = rawLog; }
    public void setTotalLines(int totalLines) { this.totalLines = totalLines; }
    public void setInfoCount(int infoCount) { this.infoCount = infoCount; }
    public void setWarnCount(int warnCount) { this.warnCount = warnCount; }
    public void setErrorCount(int errorCount) { this.errorCount = errorCount; }
    public void setSeverity(String severity) { this.severity = severity; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}