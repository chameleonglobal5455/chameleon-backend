FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9202
LABEL "Project"="ChameleonSET Controller"
WORKDIR /app
COPY ./target/chameleonset-controller-1.0.1.jar chameleonset-controller-1.0.1.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=dev", "-jar", "chameleonset-controller-1.0.1.jar"]