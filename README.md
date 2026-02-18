# ChameleonSet Hub

ChameleonSet is a microservice-based ecosystem designed to manage travel reservations, ticket bookings, and financial integrations across multiple third-party suppliers.

**NOTE: We are currently using the "pro" profile for testing purposes.**

## 🏗 System Architecture

The project is structured into three main layers:

### 1. Infrastructure Layer
- **Service Discovery (Discovery)**: Powered by Netflix Eureka. Central hub where all services register themselves at startup.
- **API Gateway (Gateway)**: The single entry point for all external requests, routing them to the appropriate microservices.
- **Redis Stack**: Used for high-speed caching and data synchronization.

### 2. Core Service Layer
- **Booking Service**: Manages reservation logic and life cycles.
- **Controller Service**: Orchestrates internal service communication and business rules.
- **Search Engine**: Handles complex queries and availability lookups.
- **Cache Event**: Manages data synchronization between services and Redis.
- **White Label**: Handles custom branding and tenant-specific configurations.
- **Financial & Payment Gateway**: Manages billing, transactions, and merchant integrations.

### 3. Integration Layer (Adapters)
Specialized services that communicate with external APIs:
- `int-travelconnection`
- `int-oneclicket`
- `int-downtown`
- `int-victorylive`

---

## 🚀 How to Run

### Prerequisites
- **Java 17+** & **Maven**
- **Docker** & **Docker Compose**
- **PostgreSQL** (running on port 5455 for this configuration)

### Step 1: Build the Project
Compile and package all services using Maven:
```bash
mvn clean install -DskipTests
```

### Step 2: Run with Docker Compose
To start the entire stack in the background:
```bash
docker-compose up -d
```

### Step 3: Sequenced Startup (Windows)
For convenience, use the provided batch script to ensure services start in the correct order (Redis -> Discovery -> Gateway -> Core -> Integrations):
```cmd
start-all.bat
```

---

## 🛠 Access Points

| Service | URL |
|---------|-----|
| **Eureka Dashboard** | [http://localhost:9761](http://localhost:9761) |
| **API Gateway** | [http://localhost:9070](http://localhost:9070) |
| **Redis Insights** | [http://localhost:8001](http://localhost:8001) |

## 📝 Debugging & Logs
To view logs for a specific service:
```bash
docker-compose logs -f [service-name]
```
Common service names: `discovery`, `gateway`, `booking`, `int-oneclicket`.

---