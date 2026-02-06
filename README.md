
# EzGear - E-commerce Backend API
<hr style="height:5px; border:none; color:#333; background-color:#333;">
Hệ thống Backend cung cấp RESTful API cho ứng dụng Web và Mobile.

[![CircleCI](https://circleci.com/gh/manhduc205/EzGear.svg?style=svg)](https://app.circleci.com/pipelines/github/manhduc205/EzGear)

[![SonarQube Cloud](https://sonarcloud.io/images/project_badges/sonarcloud-light.svg)](https://sonarcloud.io/summary/new_code?id=manhduc205_EzGear)

[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=manhduc205_EzGear&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=manhduc205_EzGear)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=manhduc205_EzGear&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=manhduc205_EzGear)
[![Duplications](https://sonarcloud.io/api/project_badges/measure?project=manhduc205_EzGear&metric=duplicated_lines_density)](https://sonarcloud.io/project/overview?id=manhduc205_EzGear)
[![Lines of Code](https://sonarcloud.io/api/project_badges/measure?project=manhduc205_EzGear&metric=ncloc)](https://sonarcloud.io/project/overview?id=manhduc205_EzGear)


## Giới thiệu 💗💎❤️

Chào mừng đến với **EzGear Backend**. Đây là một ứng dụng Spring Boot backend toàn diện phục vụ cho hệ thống thương mại điện tử. Hệ thống cung cấp các API RESTful mạnh mẽ hỗ trợ xác thực bảo mật bằng **JWT & OAuth2**, tìm kiếm sản phẩm tốc độ cao với **Elasticsearch**, và tối ưu hiệu năng thông qua **Redis Caching**.

Ứng dụng tích hợp sâu các dịch vụ bên thứ ba như thanh toán **VNPay**, vận chuyển **GHN**, lưu trữ **Cloudinary** và thông báo **Firebase**. Dự án được thiết kế để dễ dàng triển khai trên môi trường container hóa với **Docker**.

## Yêu cầu tiên quyết 


✅ Trước khi bắt đầu, hãy đảm bảo hệ thống của bạn đáp ứng các phiên bản sau:

* **Java Development Kit (JDK):** phiên bản `21` trở lên.
* **Build tool:** `Maven 3.9+`.
* **Cơ sở dữ liệu:** `MySQL 8.0+`, `MongoDB 6.0+`.
* **Search Engine:** `Elasticsearch 8.x`.
* **Caching:** `Redis 7.x`.
* **Docker & Docker Compose:** Docker version `20.10+` và Compose `2.x+`.
* **Công cụ Test:** `Postman`, `Swagger UI`.
* **Tài khoản dịch vụ:** `Firebase (FCM)`, `SendGrid`, `VNPay Sandbox`, `GHN Token`, `Google/Facebook Developer App`.

## Tính năng chính (Features) 

Hệ thống cung cấp đầy đủ các API cần thiết cho một sàn thương mại điện tử hiện đại:

### 👤 Người dùng (Customer)
- **Tài khoản:** Đăng ký, đăng nhập (Google/Facebook), quản lý hồ sơ & địa chỉ nhận hàng.
- **Mua sắm:** Tìm kiếm sản phẩm, xem tồn kho, quản lý giỏ hàng.
- **Thanh toán:** Áp dụng Voucher, đặt hàng (COD/VNPay), xem hóa đơn.
- **Cá nhân:** Theo dõi lịch sử đơn hàng, đánh giá sản phẩm (kèm ảnh).

### 🛠️ Quản trị viên (Admin)
- **Báo cáo:** Thống kê doanh thu, sản phẩm bán chạy, phân tích hàng tồn kho…
- **Kho vận:** Quản lý đa chi nhánh, nhập hàng, chuyển kho & điều chỉnh tồn kho…
- **Vận hành:** Duyệt đơn hàng, tạo vận đơn GHN, danh sách lấy hàng.
- **Tài chính:** Quản lý hóa đơn , xác nhận thanh toán thủ công/tự động.
- **Quản lý chung:** Sản phẩm, biến thể, mã giảm giá , phản hồi đánh giá.

### 🚀 Tính năng khác (System)
- **Elasticsearch:** Công cụ tìm kiếm sản phẩm tốc độ cao & đồng bộ dữ liệu.
- **Giao Hàng Nhanh (GHN):** Tự động tính phí ship & tạo vận đơn.
- **SendGrid:** Gửi mail xác thực, thông báo đơn hàng cho người dùng.
- **VNPay:** Tích hợp cổng thanh toán trực tuyến an toàn.
- **Firebase (FCM):** Gửi thông báo đẩy về trạng thái đơn hàng.
- **OAuth2:** Đăng nhập nhanh bằng Google và Facebook.
<hr style="height:5px; border:none; color:#333; background-color:#333;">

## Cấu trúc dự án (Project Structure)

```plaintext
ezgear/
│
├── data/                         # Persistent data storage for Docker containers
│   ├── elasticsearch/            # Elasticsearch data volume
│   └── mongo/                    # MongoDB data volume
├── src/
│   ├── main/
│   │   ├── java/com/manhduc205/ezgear/
│   │   │   ├── components/       # Custom Spring components (Cloudinary, Translator)
│   │   │   ├── configurations/   # Configuration classes (Redis, Firebase, Security)
│   │   │   ├── controllers/      # RESTful API controllers
│   │   │   ├── dtos/             # Data Transfer Objects
│   │   │   │   ├── request/      # DTOs for client requests
│   │   │   │   └── responses/    # DTOs for server responses
│   │   │   ├── elasticsearch/    # Elasticsearch integration logic
│   │   │   ├── enums/            # Enumeration types and constants
│   │   │   ├── exceptions/       # Custom exceptions & Global handler
│   │   │   ├── mapper/           # MapStruct interfaces for object mapping
│   │   │   ├── models/           # JPA Entities and Data models
│   │   │   ├── repositories/     # Data Access Layer (JPA/Mongo repositories)
│   │   │   ├── security/         # Security config, JWT & Auth filters
│   │   │   ├── services/         # Core business logic layer
│   │   │   ├── shipping/         # Shipping provider integration (GHN)
│   │   │   ├── utils/            # Static utility classes (Helpers)
│   │   │   └── EzgearApplication.java  # Main Spring Boot application class
│   │   │
│   │   └── resources/
│   │       ├── elasticsearch/    # Elasticsearch settings and JSON configs
│   │       ├── i18n/             # Internationalization properties (Multi-language)
│   │       ├── application.yml   # Main application configuration
│   │       └── ezgear-firebase-adminsdk...json # Firebase service account credentials
│   │
│   └── test/                     # Unit and Integration tests
│
├── .env                          # Environment variables
├── docker-compose.yml            # Docker services configuration
├── Dockerfile                    # Docker image build definition
└── pom.xml                       # Maven dependencies and build config

```
<hr style="height:5px; border:none; color:#333; background-color:#333;">

Hướng dẫn cài đặt và chạy dự án
===============================
Làm theo các bước sau để thiết lập và chạy dự án:

1. Clone repository:
```bash
   git clone https://github.com/manhduc205/EzGear.git
```
2. Di chuyển vào thư mục dự án:
```bash
  cd ezgear
  ```
3. Cấu hình biến môi trường:
Tạo file .env từ file mẫu .env.example.

Cập nhật các key của bạn (Database, Cloudinary, Mail, JWT Secret...).

4. Build dự án:
```bash

  # Sử dụng Maven
  mvn clean install
  ```
5. Chạy Docker (Khuyên dùng):
```bash
  # Chạy docker-compose để khởi tạo MySQL, Mongo, Redis, Elastic và Backend
  docker-compose up -d --build
  ```
6. Khởi tạo Database:
Database ecommerce sẽ tự động được tạo qua Docker.

Import dữ liệu mẫu (nếu cần) vào MySQL.

7. Chạy ứng dụng (Thủ công):
```bash
  mvn spring-boot:run
  # Nếu không dùng Docker cho Backend
  ```
Cơ sở dữ liệu (Database Schema)
Swagger UI
Truy cập tài liệu API tự động tại: http://localhost:8080/swagger-ui/index.html

API Documentation
Tài liệu API chi tiết được tích hợp sẵn thông qua Swagger. Bạn có thể xem danh sách endpoints và test trực tiếp trên trình duyệt.
<hr style="height:5px; border:none; color:#333; background-color:#333;">

## Demo sản phẩm
### Bạn có thể truy cập website: https://ezgear.duckdns.org (không vào được thì do tôi hết tiền =)))

---
<p align="center">
  <b>Chi tiết Sản phẩm </b><br>
  <img src="images/product-detail.jpg" width="90%" alt="Product Detail">
</p>


---

<p align="center">
  <b>Quản lý Đơn hàng </b><br>
  <img src="images/order.jpg" width="90%" alt="Order Management">
</p>

---
<p align="center">
  <b>Giao diện Quản trị</b><br>
  <img src="images/admin.jpg" width="90%" alt="Admin Dashboard">
</p>

---
## Liên hệ
- **Email:** nguyenduc2005qo@email.com
- **LinkedIn:** [Nguyễn Mạnh Đức](https://www.linkedin.com/in/%C4%91%E1%BB%A9c-nguy%E1%BB%85n-536199317/)


```text
MIT License
Copyright (c) 2025 Nguyễn Đức
```
