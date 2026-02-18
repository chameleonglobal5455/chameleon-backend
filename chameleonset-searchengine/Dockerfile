FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9204
LABEL "Project"="ChameleonSET SearchEngine"
WORKDIR /app
COPY ./target/chameleonset-searchengine-1.0.1.jar chameleonset-searchengine-1.0.1.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=dev", "-jar", "chameleonset-searchengine-1.0.1.jar"]