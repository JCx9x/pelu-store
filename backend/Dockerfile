# ---- Build stage ----
# Use the official Maven image — no need to install Maven manually
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app

# 1. Copy only pom.xml first and download dependencies.
#    This layer is cached as long as pom.xml doesn't change,
#    so rebuilds after source-only changes skip the download entirely.
COPY pom.xml .
RUN mvn dependency:go-offline -B \
    --no-transfer-progress \
    -Dmaven.wagon.http.retryHandler.count=5 \
    -Dmaven.wagon.http.connectionTimeout=60000 \
    -Dmaven.wagon.http.readTimeout=120000

# 2. Copy source and compile. Only runs Maven compile, not download.
COPY src ./src
RUN mvn package -DskipTests -B --no-transfer-progress

# ---- Runtime stage ----
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
