FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9300
LABEL "Project"="ChameleonSET Int TravelConnection"
WORKDIR /app
COPY ./target/chameleonset-int-travelconnection-1.0.1.jar chameleonset-int-travelconnection-1.0.1.jar
ENTRYPOINT ["java", "-jar", "chameleonset-int-travelconnection-1.0.1.jar"]