FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9761
WORKDIR /app
COPY ./target/chameleonset-discovery-1.0.1.jar chameleonset-discovery-1.0.1.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=dev", "-jar", "chameleonset-discovery-1.0.1.jar"]