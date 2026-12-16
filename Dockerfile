FROM maven:3.10.2-eclipse-temurin-17 AS builder
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn --batch-mode dependency:go-offline
COPY src ./src
RUN mvn --batch-mode clean package -DskipTests

FROM eclipse-temurin:17-jre-noble AS runtime
WORKDIR /app
RUN groupadd --system appgroup \
    && useradd --system --gid appgroup --home-dir /app --no-create-home user
COPY --from=builder --chown=user:appgroup /build/target/calculator-1.0.0.jar app.jar
USER user

ENTRYPOINT ["java", "-jar", "app.jar"]