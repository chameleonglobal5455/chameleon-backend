FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9304
LABEL "Project"="ChameleonSET INT-Downtown"
WORKDIR /app
COPY ./target/chameleonset-int-downtown-1.0.1.jar chameleonset-int-downtown-1.0.1.jar
ENTRYPOINT ["java", "-jar", "chameleonset-int-downtown-1.0.1.jar"]