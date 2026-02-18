FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9301
LABEL "Project"="ChameleonSET INT-OneClicket"
WORKDIR /app
COPY ./target/chameleonset-int-oneclicket-1.0.1.jar chameleonset-int-oneclicket-1.0.1.jar
ENTRYPOINT ["java", "-jar", "chameleonset-int-oneclicket-1.0.1.jar"]