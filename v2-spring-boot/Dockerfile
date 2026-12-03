# Compila con Maven y corre con un JRE liviano.
FROM maven:3.9-eclipse-temurin-21 AS compilacion
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B -ntp -q -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --uid 1001 automotora
COPY --from=compilacion /app/target/automotora-x.jar app.jar
USER automotora
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
