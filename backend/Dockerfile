# ---------- Stage 1: build the jar ----------
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# 1. copy only the Maven files first → dependencies are cached
COPY mvnw pom.xml ./
COPY .mvn .mvn
RUN ./mvnw dependency:go-offline -q

# 2. then copy the source code and build
COPY src src
RUN ./mvnw package -DskipTests -q

# ---------- Stage 2: run the jar ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

# don't run as root (security)
RUN useradd --system appuser
USER appuser

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]