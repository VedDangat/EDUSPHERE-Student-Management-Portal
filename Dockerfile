
# =====================================
# BUILD STAGE
# =====================================
FROM maven:3.9-eclipse-temurin-26 AS build

WORKDIR /app

# Copy Maven configuration
COPY pom.xml .

# Copy application source code
COPY src ./src

# Build Spring Boot application
RUN mvn -B clean package -DskipTests


# =====================================
# RUNTIME STAGE
# =====================================
FROM eclipse-temurin:26-jre

WORKDIR /app

# Copy generated Spring Boot JAR
COPY --from=build /app/target/*.jar app.jar

# Copy TiDB Cloud SSL certificates and truststore
COPY certs ./certs

# Render web service port
EXPOSE 10000

# Start Spring Boot application
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-10000} -jar app.jar"]
