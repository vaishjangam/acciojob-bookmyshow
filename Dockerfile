FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /src
COPY settings.xml pom.xml ./
COPY src src
RUN mvn -s settings.xml -B -DskipTests package \
    && cp target/bookmyshow-*.jar /tmp/app.jar

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /tmp/app.jar app.jar
COPY start.sh /app/start.sh
RUN sed -i 's/\r$//' /app/start.sh
CMD ["sh", "/app/start.sh"]
