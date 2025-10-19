# 1. Базовый образ с JDK
FROM openjdk:21-jdk-slim

# 2. Рабочая директория
WORKDIR /app

# 3. pom.xml и зависимости
COPY pom.xml ./
RUN apt-get update && apt-get install -y maven tesseract-ocr
RUN mvn dependency:go-offline -B

# 4. Исходники и собираем
COPY src ./src
RUN mvn clean package -DskipTests

# 5. Порт и команда запуска
EXPOSE 8080
CMD ["java", "-jar", "target/demo-0.0.1-SNAPSHOT.jar"]