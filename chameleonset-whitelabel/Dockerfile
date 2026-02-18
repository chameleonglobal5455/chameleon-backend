FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9200
LABEL "Project"="ChameleonSET WhiteLabel"
WORKDIR /app
COPY ./target/chameleonset-whitelabel-1.0.1.jar chameleonset-whitelabel-1.0.1.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=dev", "-jar", "chameleonset-whitelabel-1.0.1.jar"]