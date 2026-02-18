FROM eclipse-temurin:23.0.2_7-jdk
EXPOSE 9202
LABEL "Project"="ChameleonSET Booking"
WORKDIR /app
COPY ./target/chameleonset-booking-1.0.1.jar chameleonset-booking-1.0.1.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=dev", "-jar", "chameleonset-booking-1.0.1.jar"]