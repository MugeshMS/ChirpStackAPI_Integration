# ChirpStack Gateway Metadata Backend

## Overview
This project provides a Spring Boot backend to manage and expose
ChirpStack Gateway metadata via REST APIs.

The implementation covers:
- Gateway CRUD operations
- Validation and error handling
- Clean integration with ChirpStack REST APIs

This backend is intended to be used as a foundation for
ThingsBoard UI integration.

---

## Features Implemented
- Create Gateway
- Get Gateway by ID
- List Gateways (pagination)
- Update Gateway
- Delete Gateway
- Input validation
- Centralized error handling
- Proper handling of duplicate gateway scenarios

---

## Tech Stack
- Java 17+
- Spring Boot
- RestTemplate
- Maven

---

## Prerequisites
- Java 17 or above
- Maven
- Running ChirpStack instance
- ChirpStack API token
- Tenant ID

---

## Configuration

Update `application.properties`:

```properties
chirpstack.base-url=http://localhost:8090
chirpstack.api-token=YOUR_CHIRPSTACK_API_TOKEN
chirpstack.tenant-id=YOUR_TENANT_ID
server.port=9999
