# Phần 3 :
---
Nhiệm vụ 1:

## Prompt đã dùng

```text
Bạn đóng vai System Architect và Solution Architect.

Hãy đề xuất bộ Tech Stack cho hệ thống Web Monolithic tên "ArtExhibition Management" với yêu cầu:

- Quản lý người dùng gồm Visitor, Artist, Admin
- Upload ảnh tác phẩm
- ORM tối ưu phân trang và tìm kiếm động theo tên, thể loại, khoảng giá
- Bán vé giới hạn số lượng
- VIP được đặt vé sớm hơn 24h
- Đảm bảo Transaction khi nhiều người đặt vé cùng lúc

Yêu cầu trả lời:

1. Backend
2. Database
3. ORM
4. File Storage
5. Security
6. Caching
7. Transaction Strategy
8. Deployment

Giải thích lý do lựa chọn.
```

---

# Kết quả đề xuất Tech Stack

| Thành phần   | Công nghệ                            |
| ------------ | ------------------------------------ |
| Backend      | Spring Boot                          |
| Frontend     | Thymeleaf                            |
| Database     | PostgreSQL                           |
| ORM          | Spring Data JPA + Hibernate          |
| File Storage | Local Storage + MinIO                |
| Security     | Spring Security + JWT                |
| Cache        | Redis                                |
| Transaction  | Spring Transaction + Optimistic Lock |
| Deployment   | Docker                               |

---

# 1. Backend – Spring Boot

Lý do chọn:

* Phù hợp kiến trúc Monolithic
* Tích hợp tốt:

    * Spring MVC
    * Spring Data JPA
    * Spring Security
* Giảm thời gian phát triển

Áp dụng:

```plaintext
Controller
↓
Service
↓
Repository
↓
Database
```

Phù hợp với hệ thống quản trị triển lãm.

---

# 2. Database – PostgreSQL

Lý do:

* Quan hệ dữ liệu phức tạp
* Hỗ trợ Transaction mạnh (ACID)
* Tìm kiếm + phân trang tốt
* Index hiệu quả

Ví dụ:

```sql
INDEX artwork_name
INDEX category
INDEX price
```

Phù hợp:

* Dynamic Search
* Pagination

---

# 3. ORM – Spring Data JPA + Hibernate

Lý do:

* Mapping Entity dễ
* Pagination:

```java
Pageable
```

* Dynamic Query:

```java
Specification
```

Ví dụ:

```java
findAll(
 specification,
 pageable
)
```

Hỗ trợ:

* tìm theo tên
* thể loại
* khoảng giá

---

# 4. File Storage – Local + MinIO

Lý do:

Ảnh tác phẩm không nên lưu DB.

Thiết kế:

```plaintext
Artwork
│
├── image_url
│
Storage
└── artwork-image
```

Giải pháp:

DEV:

```plaintext
Local Storage
```

PROD:

```plaintext
MinIO
```

Ưu điểm:

* giảm tải database
* upload nhanh

---

# 5. Security – Spring Security + JWT

Role:

```plaintext
VISITOR
ARTIST
ADMIN
VIP
```

Quyền:

Visitor:

* xem triển lãm

Artist:

* upload tác phẩm

Admin:

* quản lý hệ thống

VIP:

* đặt vé sớm

JWT:

```plaintext
Header
Payload
Signature
```

---

# 6. Caching – Redis

Áp dụng cache:

```plaintext
Danh sách triển lãm

Danh mục tác phẩm

Số lượng vé còn lại
```

Lợi ích:

* giảm query
* tăng tốc phản hồi

---

# 7. Transaction Strategy

Yêu cầu:

Nhiều người mua cùng lúc.

Giải pháp:

```plaintext
@Transactional
+
Optimistic Lock
```

Ví dụ:

```java
@Version
private Long version;
```

Flow:

```plaintext
Đọc vé

↓

Kiểm tra tồn

↓

Trừ vé

↓

Commit
```

Nếu conflict:

```plaintext
Rollback
```

Đảm bảo:

* không bán vượt vé
* nhất quán dữ liệu

VIP đặt sớm:

```plaintext
NOW >= event_time - 24h
```

---

# 8. Deployment – Docker

Cấu trúc:

```plaintext
Docker

├── app
├── postgres
├── redis
└── minio
```

Ưu điểm:

* triển khai nhanh
* môi trường đồng nhất

---

# Nhận xét phản biện

Tôi đồng ý với đề xuất này vì:

1. Đúng yêu cầu Monolithic
2. Dễ phát triển trong phạm vi học phần
3. ORM hỗ trợ tốt tìm kiếm động
4. PostgreSQL xử lý Transaction ổn định
5. Redis hỗ trợ mở rộng sau này

Điểm cần lưu ý:

* Với quy mô nhỏ có thể bỏ Redis.
* Nếu lượng ảnh thấp có thể dùng Local Storage thay MinIO.
* Chưa cần Microservice vì tăng độ phức tạp.

```
```






### Nhiệm vụ 2 : 
ENTITY 1 — USER

Mô tả:

Quản lý tài khoản đăng nhập.

Bảng:

users

Thuộc tính:

Thuộc tính	Kiểu
id	BIGINT
full_name	VARCHAR
email	VARCHAR
password	VARCHAR
role	ENUM
is_vip	BOOLEAN
created_at	TIMESTAMP

Quan hệ:

User
│
├── 1:N Artwork
├── 1:N TicketOrder
└── 1:N Ticket
ENTITY 2 — ART_CATEGORY

Mô tả:

Danh mục tác phẩm.

Bảng:

art_categories

Thuộc tính:

Thuộc tính	Kiểu
id	BIGINT
category_name	VARCHAR

Quan hệ:

Category

1:N

Artwork

Không dùng:

category[]
ENTITY 3 — ARTWORK

Mô tả:

Thông tin tác phẩm.

Bảng:

artworks

Thuộc tính:

Thuộc tính	Kiểu
id	BIGINT
title	VARCHAR
description	TEXT
price	DECIMAL
image_url	VARCHAR
artist_id	FK
category_id	FK
created_at	TIMESTAMP

Quan hệ:

Artwork

N:1 User

N:1 Category

Thiết kế tối ưu:

INDEX(title)

INDEX(price)

INDEX(category_id)

Phục vụ:

tìm theo tên
tìm theo thể loại
lọc khoảng giá
ENTITY 4 — EXHIBITION

Mô tả:

Thông tin buổi triển lãm.

Bảng:

exhibitions

Thuộc tính:

Thuộc tính	Kiểu
id	BIGINT
exhibition_name	VARCHAR
location	VARCHAR
start_time	TIMESTAMP
end_time	TIMESTAMP
vip_open_time	TIMESTAMP
capacity	INT

Quan hệ:

Exhibition

1:N Ticket

VIP:

vip_open_time
=
start_time - 24h
ENTITY 5 — EXHIBITION_ARTWORK

Mô tả:

Một triển lãm có nhiều tác phẩm.

Một tác phẩm có thể tham gia nhiều triển lãm.

Bảng trung gian.

Bảng:

exhibition_artworks

Thuộc tính:

Thuộc tính	Kiểu
id	BIGINT
exhibition_id	FK
artwork_id	FK

Quan hệ:

Exhibition

N:M

Artwork
ENTITY 6 — TICKET

Mô tả:

Quản lý số lượng vé.

Bảng:

tickets

Thuộc tính:

Thuộc tính	Kiểu
id	BIGINT
exhibition_id	FK
total_quantity	INT
remaining_quantity	INT
version	BIGINT

Quan hệ:

Ticket

N:1 Exhibition

Tối ưu Transaction:

@Version

hỗ trợ:

Optimistic Lock
ENTITY 7 — TICKET_ORDER

Mô tả:

Đơn đặt vé.

Bảng:

ticket_orders

Thuộc tính:

Thuộc tính	Kiểu
id	BIGINT
user_id	FK
ticket_id	FK
quantity	INT
total_amount	DECIMAL
status	ENUM
order_time	TIMESTAMP

Quan hệ:

User

1:N

TicketOrder
ENTITY 8 — PAYMENT

Mô tả:

Thanh toán đơn vé.

Bảng:

payments

Thuộc tính:

Thuộc tính	Kiểu
id	BIGINT
order_id	FK
amount	DECIMAL
payment_method	VARCHAR
payment_status	ENUM
paid_at	TIMESTAMP

Quan hệ:

Payment

1:1 TicketOrder
DANH SÁCH ENTITY CUỐI CÙNG
User

ArtCategory

Artwork

Exhibition

ExhibitionArtwork

Ticket

TicketOrder

Payment