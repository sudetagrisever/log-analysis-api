package com.sude.ailogexplainer.dto;

import jakarta.validation.constraints.NotBlank;

public class LogAnalyzeRequest {

    @NotBlank(message = "rawLog cannot be blank")
    private String rawLog;

    public String getRawLog() { return rawLog; }
    public void setRawLog(String rawLog) { this.rawLog = rawLog; }
}