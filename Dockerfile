FROM eclipse-temurin:21-jdk
LABEL maintainer="Malika"
COPY build/libs/backend.jar backend.jar
ENTRYPOINT ["java","-jar","backend.jar"]