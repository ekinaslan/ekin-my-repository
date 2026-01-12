# 1. Java 21 imajını kullan
FROM eclipse-temurin:21-jdk-jammy

# 2. Çalışma dizinini ayarla
WORKDIR /app

# 3. Proje dosyalarını kopyala
COPY . .

# 4. Projeyi derle (mvnw'ye izin vererek)
RUN chmod +x mvnw && ./mvnw clean install -DskipTests

# 5. Uygulamayı çalıştır
ENTRYPOINT ["sh", "-c", "java -jar target/eureka-0.0.1-SNAPSHOT.jar"]