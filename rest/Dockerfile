# ---- Stage 1 — build the JAR inside Docker ---
FROM gradle:8.7-jdk21 AS builder

WORKDIR /app

COPY settings.gradle .
COPY build.gradle .
COPY gradlew .
COPY gradle ./gradle
COPY kafka ./kafka
COPY rest ./rest

# Build only rest module
RUN chmod +x gradlew && ./gradlew :rest:bootJar --no-daemon

# ---- Stage 2 - Runtime ------
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy the built JAR
COPY gradle ./gradle
COPY --from=builder /app/rest/build/libs/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
