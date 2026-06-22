# Account Aggregator

## Overview

Spring Boot based Account Aggregator backend implementing consent management, audit logging, and mock financial data retrieval using PostgreSQL.

## Technologies

* Java 17
* Spring Boot
* PostgreSQL
* Maven
* GitHub

## Features

### Consent APIs

* Create Consent
* Get Consent by ID
* Get All Consents
* Update Consent Status

### Audit Logging

* Consent Created
* Consent Status Updated
* Financial Data Fetched

### Financial Data API

Mock financial data retrieval based on active consent.

## Endpoints

### Create Consent

POST /consents

### Get Consent

GET /consents/{id}

### Get All Consents

GET /consents

### Update Consent Status

POST /webhook/consent-status

### Fetch Financial Data

POST /data/fetch/{consentId}

## Database

PostgreSQL is used for:

* Consent Records
* Audit Logs
* Financial Data

## Running the Application

1. Configure PostgreSQL
2. Update application.properties
3. Run:

mvn spring-boot:run

Application starts on:

http://localhost:8080
