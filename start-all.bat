@echo off
echo ================================================
echo ChameleonSet - Start All Services
echo ================================================

echo.
echo [1/5] Starting Redis...
docker-compose up -d redis
timeout /t 5 /nobreak > nul

echo.
echo [2/5] Starting Eureka Discovery...
docker-compose up -d discovery
echo Waiting for Eureka to initialize...
timeout /t 30 /nobreak > nul

echo.
echo [3/5] Starting API Gateway...
docker-compose up -d gateway
timeout /t 20 /nobreak > nul

echo.
echo [4/5] Starting Core Microservices...
docker-compose up -d booking controller whitelabel cacheevent financial paymentgateway searchengine

echo.
echo [5/5] Starting Integration Services...
docker-compose up -d int-travelconnection int-oneclicket int-downtown int-victorylive

echo.
echo ================================================
echo All services started!
echo ================================================
echo.
echo Eureka Dashboard: http://localhost:9761
echo API Gateway: http://localhost:9070
echo Redis UI: http://localhost:8001
echo.
echo Wait 2-3 minutes for all services to register with Eureka
echo.
echo To view logs: docker-compose logs -f [service-name]
echo To stop all: docker-compose down
echo.
pause
