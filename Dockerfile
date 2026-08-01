FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY LT49.java .

RUN javac LT49.java

CMD ["java", "LT49"]