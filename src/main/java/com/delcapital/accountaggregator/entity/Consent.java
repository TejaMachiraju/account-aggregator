package com.delcapital.accountaggregator.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Consent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerId;

    private String consentRequestId;

    private String gatewayTokenId;

    private String status;

    public Long getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getConsentRequestId() {
        return consentRequestId;
    }

    public void setConsentRequestId(String consentRequestId) {
        this.consentRequestId = consentRequestId;
    }

    public String getGatewayTokenId() {
        return gatewayTokenId;
    }

    public void setGatewayTokenId(String gatewayTokenId) {
        this.gatewayTokenId = gatewayTokenId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}