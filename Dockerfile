FROM maven:3-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Build the application
RUN mvn clean package -DskipTests

# Run stage
FROM eclipse-temurin:17-jre-focal
WORKDIR /app

# Copy the built jar from the build stage
COPY --from=build /app/target/MoopleDEV-1.0-SNAPSHOT.jar ./MoopleDEV.jar

# Copy configurations and data
COPY configuration.ini .
COPY world.ini .
COPY scripts ./scripts
COPY wz ./wz

# Expose ports (Logon, Channel, etc. - adjust to your needs)
EXPOSE 8484 7575 7576 7577 7578 7579

# Entry point to run the server
ENTRYPOINT ["java", "-Xmx2G", "-Dwzpath=wz", "-jar", "MoopleDEV.jar"]
