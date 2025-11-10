# Stage 1: Build the application using Amazon Corretto 21 JDK
FROM amazoncorretto:21-alpine-jdk AS build
# Set working directory in container
WORKDIR /app

# Copy script and JAR into image
COPY entrypoint.sh entrypoint.sh
COPY target/otherBackend-0.0.1-SNAPSHOT.jar app.jar

# Expose port in container (e.g., Spring Boot default port)
EXPOSE 8081

# Start up
ENTRYPOINT [ "/bin/sh" ]
CMD [ "entrypoint.sh" ]