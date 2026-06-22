package com.delcapital.accountaggregator.service;

import com.delcapital.accountaggregator.dto.ConsentRequest;
import com.delcapital.accountaggregator.dto.ConsentStatusRequest;
import com.delcapital.accountaggregator.entity.Consent;
import com.delcapital.accountaggregator.repository.ConsentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

@Service
public class ConsentService {

    private final ConsentRepository consentRepository;
    private final RestTemplate restTemplate;

    @Value("${digio.base-url}")
    private String digioBaseUrl;

    @Value("${digio.username}")
    private String digioUsername;

    @Value("${digio.password}")
    private String digioPassword;

    @Value("${digio.template-id}")
    private String templateId;

    public ConsentService(ConsentRepository consentRepository,
                          RestTemplate restTemplate) {
        this.consentRepository = consentRepository;
        this.restTemplate = restTemplate;
    }

    public Consent createConsent(ConsentRequest request) {

        Consent consent = new Consent();

        consent.setCustomerId(request.getCustomerIdentifier());
        consent.setConsentRequestId("CR-" + UUID.randomUUID());
        consent.setGatewayTokenId("GT-" + UUID.randomUUID());
        consent.setStatus("PENDING");

        return consentRepository.save(consent);
    }

    public Consent getConsent(Long id) {
        return consentRepository.findById(id).orElse(null);
    }

    public List<Consent> getAllConsents() {
        return consentRepository.findAll();
    }

    public Consent updateConsentStatus(ConsentStatusRequest request) {

        Consent consent =
                consentRepository.findById(request.getConsentId())
                        .orElse(null);

        if (consent == null) {
            return null;
        }

        consent.setStatus(request.getStatus());

        return consentRepository.save(consent);
    }
}