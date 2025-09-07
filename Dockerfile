FROM amazoncorretto:17-alpine-jdk
COPY build//libs/demo-0.0.1-SNAPSHOT.jar demo-1.0.0.jar
ENTRY