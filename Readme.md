![](images/logo_images.png)

# EzGear - E-commerce Backend API

Hệ thống Backend cung cấp RESTful API cho ứng dụng Web và Mobile.

[![CircleCI](https://circleci.com/gh/manhduc205/ezgear.svg?style=svg)](https://app.circleci.com/pipelines/github/manhduc205/ezgear)

[![SonarCloud](https://sonarcloud.io/images/project_badges/sonarcloud-black.svg)](https://sonarcloud.io/project/overview?id=manhduc205_Ezgear)
[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=manhduc205_Ezgear&metric=bugs)](https://sonarcloud.io/project/overview?id=manhduc205_Ezgear)
[![Coverage](https://sonarcloud.io/api/project_badges/measure?project=manhduc205_Ezgear&metric=coverage)](https://sonarcloud.io/project/overview?id=manhduc205_Ezgear)
[![Lines of Code](https://sonarcloud.io/api/project_badges/measure?project=manhduc205_Ezgear&metric=ncloc)](https://sonarcloud.io/project/overview?id=manhduc205_Ezgear)

Trong dự án này, mình demo các tính năng thú vị nhất của [Spring Boot](https://spring.io/projects/spring-boot) để xây dựng kiến trúc hệ thống thương mại điện tử (E-commerce).

## Giới thiệu 💗💎❤️

Chào mừng đến với **EzGear Backend**. Đây là một ứng dụng Spring Boot backend toàn diện phục vụ cho hệ thống thương mại điện tử. Hệ thống cung cấp các API RESTful mạnh mẽ hỗ trợ xác thực bảo mật bằng **JWT & OAuth2**, tìm kiếm sản phẩm tốc độ cao với **Elasticsearch**, và tối ưu hiệu năng thông qua **Redis Caching**.

Ứng dụng tích hợp sâu các dịch vụ bên thứ ba như thanh toán **VNPay**, vận chuyển **GHN**, lưu trữ **Cloudinary** và thông báo **Firebase**. Dự án được thiết kế để dễ dàng triển khai trên môi trường container hóa với **Docker**.

## Yêu cầu tiên quyết (Prerequisites) 🌀

✅ Trước khi bắt đầu, hãy đảm bảo máy bạn đáp ứng các yêu cầu sau:

- **Java Development Kit (JDK):** Phiên bản 21 trở lên.
- **Build tool:** Maven.
- **Cơ sở dữ liệu:** MySQL 8, MongoDB.
- **Search Engine:** Elasticsearch 8.x.
- **Caching:** Redis.
- **Docker & Docker Compose:** Đã cài đặt và cấu hình.
- **Công cụ Test:** Postman, Swagger UI.
- **Tài khoản dịch vụ:** Firebase (FCM), SendGrid, VNPay Sandbox, GHN Token, Google/Facebook Developer App.

## Tính năng chính (Features) ✅

Hệ thống cung cấp đầy đủ các API cần thiết cho một sàn thương mại điện tử hiện đại:

### 👤 Người dùng (Customer)
- **Tài khoản:** Đăng ký, đăng nhập (Google/Facebook), quản lý hồ sơ & sổ địa chỉ.
- **Mua sắm:** Tìm kiếm sản phẩm, xem tồn kho, quản lý giỏ hàng.
- **Thanh toán:** Áp dụng Voucher, đặt hàng (COD/VNPay), xem hóa đơn.
- **Cá nhân:** Theo dõi lịch sử đơn hàng, đánh giá sản phẩm (kèm ảnh).

### 🛠️ Quản trị viên (Admin)
- **Báo cáo:** Thống kê doanh thu, sản phẩm bán chạy, phân tích hàng tồn kho…
- **Kho vận:** Quản lý đa chi nhánh, nhập hàng, chuyển kho & điều chỉnh tồn kho…
- **Vận hành:** Duyệt đơn hàng, tạo vận đơn GHN, danh sách lấy hàng.
- **Tài chính:** Quản lý hóa đơn , xác nhận thanh toán thủ công/tự động.
- **Quản lý chung:** Sản phẩm, biến thể (SKU), mã giảm giá , phản hồi đánh giá.

### 🚀 Tính năng khác (System)
- **Elasticsearch:** Công cụ tìm kiếm sản phẩm tốc độ cao & đồng bộ dữ liệu.
- **Giao Hàng Nhanh (GHN):** Tự động tính phí ship & tạo vận đơn.
- **SendGrid:** Gửi mail xác thực, thông báo đơn hàng cho người dùng.
- **VNPay:** Tích hợp cổng thanh toán trực tuyến an toàn.
- **Firebase (FCM):** Gửi thông báo đẩy về trạng thái đơn hàng.
- **OAuth2:** Đăng nhập nhanh bằng Google và Facebook.

## Cấu trúc dự án (Project Structure)

```plaintext
ezgear/
│
├── data/                         # Dữ liệu lưu trữ bền vững cho Docker
├── src/main/java/com/manhduc205/ezgear/
│   ├── components/               # Custom Spring components (Cloudinary, Translator)
│   ├── configurations/           # Configuration classes (Redis, Firebase, Security)
│   ├── controllers/              # RESTful API controllers
│   ├── dtos/                     # Data Transfer Objects
│   ├── elasticsearch/            # Elasticsearch integration logic
│   ├── models/                   # JPA Entities and Data models
│   ├── repositories/             # Data Access Layer (JPA/Mongo repositories)
│   ├── security/                 # Security config, JWT & Auth filters
│   ├── services/                 # Core business logic layer
│   ├── shipping/                 # Shipping provider integration (GHN)
│   └── EzgearApplication.java    # Main Spring Boot application class
├── docker-compose.yml            # Docker services configuration
├── Dockerfile                    # Docker image build definition
└── pom.xml                       # Maven dependencies
Hướng dẫn cài đặt (Getting Started)
Làm theo các bước sau để thiết lập và chạy dự án:

1. Clone repository:
Bash

   git clone [https://github.com/manhduc205/ezgear.git](https://github.com/manhduc205/ezgear.git)
2. Di chuyển vào thư mục dự án:
Bash

  cd ezgear
3. Cấu hình biến môi trường:
Tạo file .env từ file mẫu .env.example.

Cập nhật các key của bạn (Database, Cloudinary, Mail, JWT Secret...).

4. Build dự án:
Bash

  # Sử dụng Maven
  mvn clean install
5. Chạy Docker (Khuyên dùng):
Bash

  # Chạy docker-compose để khởi tạo MySQL, Mongo, Redis, Elastic và Backend
  docker-compose up -d --build
6. Khởi tạo Database:
Database ecommerce sẽ tự động được tạo qua Docker.

Import dữ liệu mẫu (nếu cần) vào MySQL.

7. Chạy ứng dụng (Thủ công):
Bash

  # Nếu không dùng Docker cho Backend
  mvn spring-boot:run
Cơ sở dữ liệu (Database Schema)
Swagger UI
Truy cập tài liệu API tự động tại: http://localhost:8080/swagger-ui/index.html

PostMan Client
Công nghệ sử dụng (Technologies Used)
Java 21: Ngôn ngữ lập trình chính.

Spring Boot 3.5.5: Framework phát triển ứng dụng Enterprise.

Maven: Quản lý dependency và build tool.

Database: MySQL 8 (JPA), MongoDB (Logs/Chat).

Elasticsearch: Search Engine tốc độ cao.

Redis: In-memory caching & session storage.

Security: JWT, OAuth2, Spring Security.

Integration: VNPay, GHN, SendGrid, Firebase, Cloudinary.

API Documentation
Tài liệu API chi tiết được tích hợp sẵn thông qua Swagger. Bạn có thể xem danh sách endpoints và test trực tiếp trên trình duyệt.

Contributing
Nếu bạn muốn đóng góp cho sự phát triển của dự án, vui lòng tuân thủ các hướng dẫn đóng góp của chúng tôi. Tạo Pull Request hoặc mở Issue để thảo luận.

License
Dự án được cấp phép theo MIT License.

Plaintext

MIT License
Copyright (c) 2024 Mạnh Đức
