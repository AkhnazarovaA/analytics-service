# Analytics Service

Analytics Service is a microservice for the Finance Tracker project.

It consumes transaction events from Kafka and builds analytics data such as expense summaries by category. The service is built as a separate Spring Boot application to practice microservice architecture, asynchronous communication, and event-driven design.

## Tech Stack

- Java
- Spring Boot
- Spring Kafka
- PostgreSQL
- Flyway
- Docker

## Purpose

This service is used to:
- consume transaction-related events from the main Finance Tracker service
- process analytics data independently
- expose analytics endpoints for reporting and summaries

## Architecture Idea

- `finance-tracker` publishes transaction events to Kafka
- `analytics-service` consumes those events
- analytics data is stored in its own database
- the service provides read-focused analytics endpoints

## Current Status

At the moment, the service is able to:
- run independently
- connect to Kafka
- consume transaction events from the main service

## Next Steps

- persist consumed events into analytics tables
- expose summary endpoints
- support category-based expense aggregation
- handle update/delete events
