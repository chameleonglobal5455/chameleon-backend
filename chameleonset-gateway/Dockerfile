FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9070
WORKDIR /app
COPY ./target/chameleonset-gateway-1.0.1.jar chameleonset-gateway-1.0.1.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=dev", "-jar", "chameleonset-gateway-1.0.1.jar"]