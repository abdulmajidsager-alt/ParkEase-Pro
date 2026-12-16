# Build image; desktop UI needs an X11/Wayland display when run in a container.
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q -DskipTests package
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/parkease-pro-2.0.0.jar /app/parkease.jar
VOLUME ["/data"]
ENV JAVA_OPTS=""
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -Duser.home=/data -jar /app/parkease.jar"]
