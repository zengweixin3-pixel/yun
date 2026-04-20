FROM java:8-alpine

EXPOSE 8080

ADD target/yu-picture-backed-0.0.1-SNAPSHOT.jar app.jar
RUN bash -c 'touch /app.jar'

ENTRYPOINT ["java", "-jar", "/app.jar", "--spring.profiles.active=pro"]
