# ---------- Stage 1: Build stage ----------
FROM eclipse-temurin:27-jdk AS build

# Set working directory
WORKDIR /app

# Copy Maven wrapper and pom.xml, then download dependencies (cached layer)
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .
RUN sed -i 's/\r$//' mvnw && chmod +x mvnw
RUN ./mvnw -B dependency:go-offline

# Copy source code
COPY src ./src

# Build the application
RUN ./mvnw -B clean package -DskipTests


# ---------- Stage 2: Run stage ----------
FROM eclipse-temurin:27-jre

# Set working directory
WORKDIR /app

# Run as a non-root user
RUN useradd --system --create-home appuser

# Copy jar from build stage
COPY --from=build /app/target/*.jar app.jar

USER appuser

# Expose application port (dev profile runs on 8080)
EXPOSE 8080

# Run the Spring Boot app
ENTRYPOINT ["java", "-jar", "app.jar"]