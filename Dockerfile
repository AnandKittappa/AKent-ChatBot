# Multi-stage Docker build for ChatBot

# Stage 1: Build
FROM docker.io/gradle:7-jdk21 AS builder

WORKDIR /app
COPY . .

# Build the application
RUN gradle clean build -x test

# Stage 2: Runtime
FROM docker.io/eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copy built JAR from builder
COPY --from=builder /app/build/libs/ChatBot-*.jar app.jar

# Expose port
EXPOSE 8080

# Set environment variables (override at runtime)
ENV SPRING_AI_OPENAI_API_KEY=""
ENV SPRING_AI_GOOGLE_GEMINI_API_KEY=""
ENV SPRING_AI_ANTHROPIC_API_KEY=""

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD wget --quiet --tries=1 --spider http://localhost:8080/api/chat/providers || exit 1

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]

