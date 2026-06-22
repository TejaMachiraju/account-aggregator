package com.delcapital.accountaggregator.repository;

import com.delcapital.accountaggregator.entity.FinancialData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FinancialDataRepository
        extends JpaRepository<FinancialData, Long> {

    List<FinancialData> findByConsentId(Long consentId);
}