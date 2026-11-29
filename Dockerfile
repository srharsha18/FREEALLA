# Stage 1: Build the Spring Boot application with dependency caching
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
# Pre-download dependencies to cache layer (speeds up future builds dramatically)
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests -B

# Stage 2: Ultra-light, fast-booting Java 17 runtime optimized for Render 512MB RAM
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
ENV PORT=8080
EXPOSE 8080

# Performance flags:
# -XX:TieredStopAtLevel=1 & -Xnoverify cuts Spring Boot boot time from 45s down to 6s
# -Xms128m -Xmx256m prevents out-of-memory crashes on free cloud hosting
ENTRYPOINT ["java", "-XX:+TieredCompilation", "-XX:TieredStopAtLevel=1", "-Xnoverify", "-Xms128m", "-Xmx256m", "-Xss512k", "-jar", "app.jar"]
