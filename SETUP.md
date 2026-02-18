# ChameleonSet - Local Development Setup Guide

## Overview
This guide will help you set up and run the ChameleonSet microservices platform locally using Docker containers with a local PostgreSQL database.

## Prerequisites

### Required Software
- ✅ **Docker Desktop** - Running and accessible
- ✅ **PostgreSQL** - Running locally on port 5455
- ✅ **Java 23** - Check: `java -version`
- ✅ **Maven** - Check: `mvn -version`
- ✅ **Node.js** (for frontend) - Check: `node -v`
- ✅ **Git** - Check: `git --version`

### Verify PostgreSQL
```powershell
# Check if PostgreSQL is running on port 5455
netstat -an | findstr "5455"

# Verify database exists  
# Connect with pgAdmin or psql and confirm 'chameleon_DB' database exists
```

## Setup Steps

### 1. Start Redis Container

Redis must be running before starting any microservices:

```powershell
# Start Redis Stack with Docker Compose
cd c:\Users\Administrator\Desktop\chameleonsethub-main
docker-compose up -d redis

# Verify Redis is running
docker exec chameleon-redis redis-cli ping
# Should return: PONG
```

### 2. Build All Microservices

Build all services at once from the root directory:

```powershell
cd c:\Users\Administrator\Desktop\chameleonsethub-main
mvn clean package -DskipTests
```

This will build all 12+ microservices. **Note:** This may take 10-15 minutes on first run.

### 3. Start Services with Docker Compose

Start all services in the correct order:

```powershell
# Start discovery service first
docker-compose up -d discovery

# Wait 30 seconds for Eureka to fully start
Start-Sleep -Seconds 30

# Start gateway
docker-compose up -d gateway

# Wait 20 seconds
Start-Sleep -Seconds 20

# Start all other services
docker-compose up -d booking controller whitelabel cacheevent financial paymentgateway searchengine int-travelconnection int-oneclicket int-downtown int-victorylive
```

**Or start everything at once:**
```powershell
docker-compose up -d
```

### 4. Verify Service Registration

**Check Eureka Dashboard:**
```
http://localhost:9761
```

You should see all services registered within 2-3 minutes.

**Services to look for:**
- GATEWAY
- CHAMELEONSET-BOOKING
- CHAMELEONSET-CONTROLLER  
- CHAMELEONSET-WL
- CHAMELEONSET-CACHE-EVENT
- CHAMELEONSET-FINANCIAL
- CHAMELEONSET-PAYMENTGATEWAY
- CHAMELEONSET-SEARCHENGINE

### 5. Check Service Health

```powershell
# Gateway health
curl http://localhost:9070/actuator/health

# Booking service health
curl http://localhost:9203/actuator/health

# Controller service health
curl http://localhost:9202/actuator/health
```

### 6. Setup Frontend

```powershell
cd Frontend/chameleonset-main

# Install dependencies
npm install

# Start development server
npm run dev
```

Frontend will be available at: **http://localhost:5173**

## Service Ports Reference

| Service | Port | URL |
|---------|------|-----|
| Eureka Discovery | 9761 | http://localhost:9761 |
| API Gateway | 9070 | http://localhost:9070 |
| Controller | 9202 | http://localhost:9202 |
| Booking | 9203 | http://localhost:9203 |
| White Label | 9200 | http://localhost:9200 |
| Cache Event | 9201 | http://localhost:9201 |
| Financial | 9205 | http://localhost:9205 |
| Payment Gateway | 9303 | http://localhost:9303 |
| Search Engine | 9204 | http://localhost:9204 |
| PostgreSQL | 5455 | localhost:5455 |
| Redis | 6379 | localhost:6379 |
| Redis UI | 8001 | http://localhost:8001 |

## Troubleshooting

### Services won't start

**1. Check Docker is running:**
```powershell
docker ps
```

**2. Check logs for a specific service:**
```powershell
docker logs chameleon-booking
docker logs chameleon-gateway --follow
```

**3. PostgreSQL connection issues:**
```
Error: Connection refused postgresql://host.docker.internal:5455
```
**Fix:** Ensure PostgreSQL is running on port 5455 and accepting connections from Docker

**4. Redis connection issues:**
```powershell
# Restart Redis
docker-compose restart redis
```

### Eureka shows no instances

**Wait 2-3 minutes** - Services take time to register

**Check service logs:**
```powershell
docker logs discovery
```

### Database connection errors

**`chameleon_DB` database not found:**
```sql
-- Connect to PostgreSQL and create the database
CREATE DATABASE "chameleon_DB";
```

### Port already in use

```powershell
# Find process using port (e.g., 9761)
netstat -ano | findstr ":9761"

# Kill the process  
taskkill /PID <process_id> /F
```

## Stopping Services

### Stop all services:
```powershell
docker-compose down
```

### Stop but keep data:
```powershell
docker-compose stop
```

### Stop and remove volumes (clean slate):
```powershell
docker-compose down -v
```

## Configuration Changes Made

### OAuth2 Security
✅ Disabled OAuth2 security in ALL microservices for local development
- No Keycloak required
- All endpoints accessible without authentication

### Database Connection  
✅ All services configured to use local PostgreSQL:
- Host: `host.docker.internal` (accessible from Docker containers)
- Port: `5455`
- Database: `chameleon_DB`
- User: `postgres`
- Password: `5455`

### Service Discovery
✅ All services register with Eureka at: `http://discovery:9761/eureka/`

### Redis
✅ All services connect to Redis container:
- Host: `redis` (Docker service name)
- Port: `6379`
- No password

## Next Steps

1. **Access Swagger UI** through Gateway:
   - http://localhost:9070/swagger-ui.html

2. **Test API endpoints** through Gateway:
   - http://localhost:9070/booking/...
   - http://localhost:9070/controller/...
   - http://localhost:9070/wl/...

3. **Monitor logs**:
   ```powershell
   docker-compose logs -f booking
   ```

4. **Database Management**:
   - Use pgAdmin or DBeaver to connect to PostgreSQL on port 5455
   - View tables created by JPA

## Production Notes

> [!WARNING]
> **Security Disabled**
> 
> This configuration has OAuth2 completely disabled. DO NOT use this configuration in production!
> 
> For production deployment:
> - Re-enable OAuth2 security
> - Configure proper Keycloak integration
> - Use secure passwords
> - Enable HTTPS

## Support

If you encounter issues not covered in troubleshooting:
1. Check service logs: `docker logs <service-name>`
2. Verify all prerequisites are met
3. Ensure PostgreSQL is accessible from Docker (`host.docker.internal:5455`)
4. Check Redis is running: `docker ps | grep redis`
