
FROM eclipse-temurin:21-jre-alpine

# Tạo user 'ezgear' để chạy ứng dụng cho bảo mật
RUN addgroup -S ezgear && adduser -S ezgear -G ezgear

# Tạo thư mục làm việc
WORKDIR /app

ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

RUN chown ezgear:ezgear app.jar

USER ezgear:ezgear

ENTRYPOINT ["java", "-jar", "app.jar"]

# -d: Chạy container ở chế độ nền (detach mode)
# -p 8080:8080: Chuyển tiếp cổng 8080 từ container sang cổng 8080 trên máy tính host
# -v "$(pwd):/app": Mount thư mục hiện tại của máy tính host vào /app trong container