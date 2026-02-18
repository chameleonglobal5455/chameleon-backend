FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9303
LABEL "Project"="ChameleonSET SearchEngine"
WORKDIR /app
COPY ./target/chameleonset-paymentgateway-1.0.1.jar chameleonset-paymentgateway-1.0.1.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=dev", "-jar", "chameleonset-paymentgateway-1.0.1.jar"]