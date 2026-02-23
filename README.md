# HubSpot Contacts Integration — Java (Google HTTP Client)

## Overview

This project implements a simple Java-based integration with the HubSpot CRM Contacts API using the Google HTTP Client library.
The goal is to demonstrate how a backend service communicates with an external SaaS platform using authenticated REST APIs while maintaining clean architecture and logging.

The application supports:

* Fetching contacts (GET)
* Creating a contact (POST)
* Structured request modelling using POJOs
* Token-based authentication via HubSpot Private App
* Logging for observability

---

## Objective

To understand real-world third-party API integration patterns including:

* HTTP client abstraction
* Request/response modeling
* Authentication using access tokens
* Service layer separation
* Logging and debugging external API calls

---

## Tech Stack

* Java (Core)
* Maven
* Google HTTP Client
* Gson (JSON serialization)
* SLF4J Logging
* HubSpot CRM Contacts API

---

## Architecture / Design

The project follows a layered structure:

**Main**

* Entry point
* Creates client and service objects
* Triggers demo calls

**HubspotService (Service Layer)**

* Business layer
* Exposes operations: getContacts(), createContact()
* Delegates HTTP work to client

**HubspotClient (Integration Layer)**

* Handles HTTP communication
* Builds requests (GET / POST)
* Serializes request body
* Parses response
* Adds Authorization header

**Model (Request Wrapper)**
**

* ContactRequest → wraps properties object
* Represents HubSpot API request structure

**Config**

* Stores base URL, endpoint path
* Reads access token from environment variable

---

## Authentication

The integration uses **HubSpot Private App Access Token**.

The token is:

* Passed in Authorization header
* Format: Bearer <ACCESS_TOKEN>
* Stored via environment variable for security

---

## Request Flow

### Create Contact Flow

1. Service receives create request
2. Client builds ContactProperties object
3. Wrapped inside ContactRequest
4. Serialized to JSON using Gson
5. POST request executed via Google HTTP Client
6. Response returned as string

### Get Contacts Flow

1. Service calls client
2. Client executes GET request
3. Response logged and returned

---

## Logging Strategy

SLF4J logging is used to track:

* API endpoints called
* Request payload (debug)
* Response status
* Errors from HubSpot

This helps debugging integration failures such as 400 responses.

---

## Learning 

* How external SaaS integrations work in backend systems
* Designing a reusable API client layer
* Importance of request modelling instead of Maps
* Handling authentication securely
* Logging for production debugging
* Understanding API error handling

---


---

## Conclusion

This  demonstrates a real backend integration pattern where a service communicates with a third-party CRM using structured models, a dedicated client layer, and secure authentication.

