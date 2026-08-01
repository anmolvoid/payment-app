# Payment App Microservices

This project is a sample microservices-based payment application built to demonstrate how a real-world payment platform can be split into independent services.

The goal of this project is to show how different services can work together to handle:
- user registration and profile management
- wallet balance and money movement
- notifications for users
- reward points for transactions
- centralized request routing through an API gateway

## What this project is about

Think of this as a simplified payment ecosystem where each business capability is separated into its own service.

Instead of building everything in one monolithic application, the system is divided into smaller services that can evolve independently.

## Main business flow

A typical flow in this project looks like this:

1. A client sends a request through the API gateway.
2. The gateway routes the request to the correct service.
3. The user service handles user-related operations.
4. The wallet service manages balances, credits, debits, holds, and captures.
5. The notification service creates notifications for users.
6. The reward service can process reward-related events.
7. Kafka is used for asynchronous communication between services where a direct response is not required.

## Architecture

Client
  -> API Gateway
     -> User Service
     -> Notification Service
     -> Wallet Service
     -> Reward Service

## Services in this project

- User Service
  - Runs on port 8081
  - Handles user registration and fetching user information.
  - Purpose: manage identity and account basics.

- Notification Service
  - Runs on port 8084
  - Handles creating and viewing notifications.
  - Purpose: keep users informed about important actions.

- Wallet Service
  - Runs on port 8088
  - Handles wallet creation, crediting, debiting, holds, and captures.
  - Purpose: manage money movement safely.

- Reward Service
  - Runs on port 8089
  - Handles reward-related data and reward retrieval.
  - Purpose: support loyalty or incentive features.

- API Gateway
  - Runs on port 8080
  - Acts as the single entry point for incoming requests.
  - Purpose: route requests to the appropriate backend service.

## Communication style

This project demonstrates two common communication patterns:

- Synchronous communication with Feign
  - Used when one service needs an immediate response from another service.
  - Example: notification service validating a user before creating a notification.

- Asynchronous communication with Kafka
  - Used when services should work independently and not block each other.
  - Example: event-driven processing for reward or notification actions.

## How to run the project

Run each service separately from the project root.

### 1. User Service
```powershell
cd user-service
mvn spring-boot:run
```

### 2. Notification Service
```powershell
cd notification-service
mvn spring-boot:run
```

### 3. Wallet Service
```powershell
cd wallet-service
mvn spring-boot:run
```

### 4. Reward Service
```powershell
cd reward-service
mvn spring-boot:run
```

### 5. API Gateway
```powershell
cd api-gateway
mvn spring-boot:run
```

## Swagger / API documentation

Once the services are running, you can open the Swagger UI here:

- User Service: http://localhost:8081/swagger-ui/index.html
- Notification Service: http://localhost:8084/swagger-ui/index.html
- Wallet Service: http://localhost:8088/swagger-ui/index.html

## API documentation files

Detailed service-wise API documentation is available here:

- [user-service/USER_SERVICE_API.md](user-service/USER_SERVICE_API.md)
- [notification-service/NOTIFICATION_SERVICE_API.md](notification-service/NOTIFICATION_SERVICE_API.md)
- [wallet-service/WALLET_SERVICE_API.md](wallet-service/WALLET_SERVICE_API.md)
- [reward-service/REWARD_SERVICE_API.md](reward-service/REWARD_SERVICE_API.md)

## Why this project matters

This project is useful for learning and demonstrating:
- microservice architecture
- API gateway pattern
- service-to-service communication
- event-driven design with Kafka
- separation of concerns in a distributed application

## Notes

This is a learning/demo-style implementation. It is designed to explain the concepts clearly and show how a payment platform can be structured, rather than trying to be a full production-ready banking system.
