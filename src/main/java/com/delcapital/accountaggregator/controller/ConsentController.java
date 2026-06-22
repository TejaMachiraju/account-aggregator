package com.delcapital.accountaggregator.controller;

import com.delcapital.accountaggregator.dto.ConsentRequest;
import com.delcapital.accountaggregator.dto.ConsentStatusRequest;
import com.delcapital.accountaggregator.entity.Consent;
import com.delcapital.accountaggregator.entity.FinancialData;
import com.delcapital.accountaggregator.service.ConsentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ConsentController {

    private final ConsentService consentService;

    public ConsentController(ConsentService consentService) {
        this.consentService = consentService;
    }

    @PostMapping("/consents")
    public Consent createConsent(@RequestBody ConsentRequest request) {
        return consentService.createConsent(request);
    }

    @GetMapping("/consents/{id}")
    public Consent getConsent(@PathVariable Long id) {
        return consentService.getConsent(id);
    }

    @GetMapping("/consents")
    public List<Consent> getAllConsents() {
        return consentService.getAllConsents();
    }

    @PostMapping("/webhook/consent-status")
    public Consent updateConsentStatus(
            @RequestBody ConsentStatusRequest request) {

        return consentService.updateConsentStatus(request);
    }

    @PostMapping("/data/fetch/{consentId}")
    public FinancialData fetchFinancialData(
            @PathVariable Long consentId) {

        return consentService.fetchFinancialData(consentId);
    }
}