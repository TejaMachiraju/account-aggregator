package com.delcapital.accountaggregator.dto;

public class ConsentStatusRequest {

    private Long consentId;
    private String status;

    public Long getConsentId() {
        return consentId;
    }

    public void setConsentId(Long consentId) {
        this.consentId = consentId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}