FROM gradle:8.14.3-jdk17 AS build
WORKDIR /app
COPY . .
RUN gradle bootJar --no-daemon
FROM eclipse-temurin:17-jre-jammy
RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/*
RUN groupadd --system clinic && useradd --system --gid clinic clinic
WORKDIR /app
COPY --from=build --chown=clinic:clinic /app/build/libs/axiom-clinic-1.0.0.jar app.jar
USER clinic
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
