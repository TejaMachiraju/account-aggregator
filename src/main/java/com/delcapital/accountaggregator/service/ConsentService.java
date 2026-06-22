package com.delcapital.accountaggregator.service;

import com.delcapital.accountaggregator.dto.ConsentRequest;
import com.delcapital.accountaggregator.dto.ConsentStatusRequest;
import com.delcapital.accountaggregator.entity.AuditLog;
import com.delcapital.accountaggregator.entity.Consent;
import com.delcapital.accountaggregator.entity.FinancialData;
import com.delcapital.accountaggregator.repository.AuditLogRepository;
import com.delcapital.accountaggregator.repository.ConsentRepository;
import com.delcapital.accountaggregator.repository.FinancialDataRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

@Service
public class ConsentService {

    private final ConsentRepository consentRepository;
    private final AuditLogRepository auditLogRepository;
    private final FinancialDataRepository financialDataRepository;
    private final RestTemplate restTemplate;

    @Value("${digio.base-url}")
    private String digioBaseUrl;

    @Value("${digio.username}")
    private String digioUsername;

    @Value("${digio.password}")
    private String digioPassword;

    @Value("${digio.template-id}")
    private String templateId;

    public ConsentService(
            ConsentRepository consentRepository,
            AuditLogRepository auditLogRepository,
            FinancialDataRepository financialDataRepository,
            RestTemplate restTemplate) {

        this.consentRepository = consentRepository;
        this.auditLogRepository = auditLogRepository;
        this.financialDataRepository = financialDataRepository;
        this.restTemplate = restTemplate;
    }

    public Consent createConsent(ConsentRequest request) {

        Consent consent = new Consent();

        consent.setCustomerId(request.getCustomerIdentifier());
        consent.setConsentRequestId("CR-" + UUID.randomUUID());
        consent.setGatewayTokenId("GT-" + UUID.randomUUID());
        consent.setStatus("PENDING");

        Consent savedConsent = consentRepository.save(consent);

        AuditLog auditLog = new AuditLog();
        auditLog.setConsentId(savedConsent.getId());
        auditLog.setAction("CONSENT_CREATED");
        auditLog.setDetails("Consent created for customer " + savedConsent.getCustomerId());

        auditLogRepository.save(auditLog);

        return savedConsent;
    }

    public Consent getConsent(Long id) {
        return consentRepository.findById(id).orElse(null);
    }

    public List<Consent> getAllConsents() {
        return consentRepository.findAll();
    }

    public Consent updateConsentStatus(ConsentStatusRequest request) {

        Consent consent = consentRepository
                .findById(request.getConsentId())
                .orElse(null);

        if (consent == null) {
            return null;
        }

        consent.setStatus(request.getStatus());

        Consent updatedConsent = consentRepository.save(consent);

        AuditLog auditLog = new AuditLog();
        auditLog.setConsentId(updatedConsent.getId());
        auditLog.setAction("CONSENT_STATUS_UPDATED");
        auditLog.setDetails("Status changed to " + request.getStatus());

        auditLogRepository.save(auditLog);

        return updatedConsent;
    }

    public FinancialData fetchFinancialData(Long consentId) {

        FinancialData data = new FinancialData();

        data.setConsentId(consentId);
        data.setAccountNumber("XXXX1234");
        data.setBalance(50000.00);
        data.setAccountType("SAVINGS");

        FinancialData savedData = financialDataRepository.save(data);

        AuditLog auditLog = new AuditLog();
        auditLog.setConsentId(consentId);
        auditLog.setAction("FINANCIAL_DATA_FETCHED");
        auditLog.setDetails("Mock financial data fetched");

        auditLogRepository.save(auditLog);

        return savedData;
    }
}