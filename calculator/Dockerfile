# ---- Stage 1 - build ----
FROM gradle:8.7-jdk21 AS builder
WORKDIR /app

# Copy root files first for caching
COPY settings.gradle .
COPY build.gradle .
COPY gradlew .
COPY gradle ./gradle
COPY kafka ./kafka
COPY calculator ./calculator

# Build only calculator module
RUN chmod +x gradlew && ./gradlew :calculator:bootJar --no-daemon

# ---- Stage 2 - runtime ----
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY gradle ./gradle
COPY --from=builder /app/calculator/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
