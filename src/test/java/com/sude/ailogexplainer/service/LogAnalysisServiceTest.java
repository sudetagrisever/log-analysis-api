package com.sude.ailogexplainer.service;

import com.sude.ailogexplainer.dto.LogAnalyzeRequest;
import com.sude.ailogexplainer.dto.LogAnalyzeResponse;
import com.sude.ailogexplainer.entity.LogAnalysis;
import com.sude.ailogexplainer.repository.LogAnalysisRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LogAnalysisServiceTest {

    @Test
    void analyzeAndSave_shouldCalculateCountsAndSaveEntity() {
        // given
        LogAnalysisRepository repository = mock(LogAnalysisRepository.class);
        LogAnalysisService service = new LogAnalysisService(repository);

        String rawLog = """
                INFO app started
                WARN cache miss
                ERROR NullPointerException happened
                ERROR database timeout
                INFO user logged in
                """;

        LogAnalyzeRequest request = new LogAnalyzeRequest();
        request.setRawLog(rawLog);

        // when
        LogAnalyzeResponse response = service.analyzeAndSave(request);

        // then - response checks
        assertEquals(5, response.totalLines());
        assertEquals(2, response.errorCount());
        assertNotNull(response.severity());
        assertNotNull(response.patternCounts());
        assertTrue(response.patternCounts().containsKey("NullPointerException"));

        // then - repository save called
        ArgumentCaptor<LogAnalysis> captor = ArgumentCaptor.forClass(LogAnalysis.class);
        verify(repository, times(1)).save(captor.capture());

        LogAnalysis saved = captor.getValue();
        assertEquals(5, saved.getTotalLines());
        assertEquals(2, saved.getErrorCount());
        assertEquals(1, saved.getWarnCount());
        assertEquals(2, saved.getInfoCount());
        assertNotNull(saved.getCreatedAt());
        assertNotNull(saved.getSeverity());
    }
}