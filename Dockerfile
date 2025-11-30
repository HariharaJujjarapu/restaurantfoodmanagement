FROM maven:3.9.4-eclipse-temurin-21-alpine AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -X package -DskipTests

FROM eclipse-temurin:21-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar restaurantfoodmanagement.jar
EXPOSE 8300
ENTRYPOINT ["java", "-jar", "restaurantfoodmanagement.jar"]
