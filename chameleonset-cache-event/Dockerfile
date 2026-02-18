FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9201
LABEL "Project"="ChameleonSET Cache Event"
WORKDIR /app
COPY ./target/chameleonset-cache-event-1.0.1.jar chameleonset-cache-event-1.0.1.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=dev", "-jar", "chameleonset-cache-event-1.0.1.jar"]