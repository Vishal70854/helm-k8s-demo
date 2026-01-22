# Use Eclipse Temurin JDK 17 as base image
FROM eclipse-temurin:17-jdk

# Set working directory inside the container
WORKDIR /app

# Copy the compiled Java application jar file into the container
COPY ./target/spring-docker.jar /app

# Expose the port that the spring boot application will run on
EXPOSE 8080

#Command to run the application
CMD ["java","-jar","spring-docker.jar"]