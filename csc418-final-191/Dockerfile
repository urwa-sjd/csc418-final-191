FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package
FROM eclipse-temurin:17-jre
WORKDIR /app
ENV REG_NO="FA23-BSE-191"
COPY --from=build /workspace/target/shopcalc.jar /app/shopcalc.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/shopcalc.jar"]
