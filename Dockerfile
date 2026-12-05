FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY Banking-System/ .

RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests

EXPOSE 8082

CMD ["sh", "-c", "java -jar -Dserver.port=${PORT:-8082} target/Banking-System-0.0.1-SNAPSHOT.jar"]