# syntax=docker/dockerfile:1

FROM eclipse-temurin:25-jdk AS builder
WORKDIR /workspace

COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
RUN chmod +x gradlew

# Resolve build dependencies in a cacheable layer before application sources change.
RUN --mount=type=cache,target=/root/.gradle \
    ./gradlew dependencies --no-daemon

COPY src ./src
RUN --mount=type=cache,target=/root/.gradle \
    ./gradlew bootJar --no-daemon

FROM eclipse-temurin:25-jre
WORKDIR /app

LABEL org.opencontainers.image.source="https://github.com/stefen-ly/Spring-Practice-EA02" \
      org.opencontainers.image.title="elearning-api" \
      org.opencontainers.image.description="Elearning Spring Boot API"

RUN useradd --system --uid 10001 --create-home --home-dir /home/spring spring
COPY --from=builder --chown=spring:spring /workspace/build/libs/app.jar /app/app.jar

USER spring
EXPOSE 8282

ENV JAVA_OPTS=""
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar /app/app.jar"]
