package com.sude.ailogexplainer.repository;

import com.sude.ailogexplainer.entity.LogAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogAnalysisRepository extends JpaRepository<LogAnalysis, Long> {
}