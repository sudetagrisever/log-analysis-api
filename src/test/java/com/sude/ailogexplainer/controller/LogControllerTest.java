package com.sude.ailogexplainer.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sude.ailogexplainer.dto.LogAnalyzeRequest;
import com.sude.ailogexplainer.dto.LogAnalyzeResponse;
import com.sude.ailogexplainer.service.LogAnalysisService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {LogController.class, HealthController.class})
class LogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LogAnalysisService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldAnalyzeLogSuccessfully() throws Exception {

        LogAnalyzeResponse mockResponse =
                new LogAnalyzeResponse(
                        3,
                        1,
                        "MEDIUM",
                        Map.of("NullPointerException", 1L)
                );

        when(service.analyzeAndSave(any()))
                .thenReturn(mockResponse);

        LogAnalyzeRequest request = new LogAnalyzeRequest();
        request.setRawLog("ERROR test");

        mockMvc.perform(post("/logs/analyze")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.severity").value("MEDIUM"))
                .andExpect(jsonPath("$.totalLines").value(3));
    }

    @Test
    void shouldReturnBadRequestWhenRawLogIsMissing() throws Exception {

        LogAnalyzeRequest request = new LogAnalyzeRequest();
        request.setRawLog("");

        mockMvc.perform(post("/logs/analyze")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnHistory() throws Exception {

        when(service.getHistory(5))
                .thenReturn(java.util.List.of());

        mockMvc.perform(get("/logs/history?limit=5"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturnHealthStatus() throws Exception {

        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}