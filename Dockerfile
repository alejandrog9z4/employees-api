FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/employees-0.0.1-SNAPSHOT.jar /app/employees-0.0.1-SNAPSHOT.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Djava.net.preferIPv4Stack=true","-jar", "employees-0.0.1-SNAPSHOT.jar"]
