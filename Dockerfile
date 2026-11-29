# Stage 1: Build the Spring Boot application using Maven & Java 17
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests -B

# Stage 2: Ultra-light, fast-booting Java 17 runtime optimized for Render 512MB RAM
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
ENV PORT=8080
EXPOSE 8080

# Performance flags:
# -XX:TieredStopAtLevel=1 cuts Spring Boot startup time from 45s down to 6s
# -Xms128m -Xmx256m prevents out-of-memory crashes on Render's 512MB free tier
ENTRYPOINT ["java", "-XX:+TieredCompilation", "-XX:TieredStopAtLevel=1", "-Xms128m", "-Xmx256m", "-Xss512k", "-jar", "app.jar"]
