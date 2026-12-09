# CyberGuard

Multi-agent cybersecurity monitoring and threat detection system for local networks.

## Project goals

- Security event monitoring.
- Threat detection and analysis.
- Automated incident response simulation.
- Security notifications.
- Communication between autonomous software agents.

## Technology Stack

- Java 25
- Spring Boot 4.2.0
- Maven
- JUnit

## Planned Technologies

- RabbitMQ
- MySQL
- Spring Data JPA
- Docker
- Thymeleaf

## Getting Started

Requirements: Java 25.

Run the application on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

## REST API

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/health | Application health status |

## Testing

```powershell
.\mvnw.cmd test
```

## Project Status

Under active development.