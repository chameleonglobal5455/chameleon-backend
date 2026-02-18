FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9205
LABEL "Project"="ChameleonSET Financial"
WORKDIR /app
COPY ./target/chameleonset-financial-1.0.1.jar chameleonset-financial-1.0.1.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=dev", "-jar", "chameleonset-financial-1.0.1.jar"]