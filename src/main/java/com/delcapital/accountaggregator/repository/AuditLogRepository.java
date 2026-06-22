package com.delcapital.accountaggregator.repository;

import com.delcapital.accountaggregator.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}