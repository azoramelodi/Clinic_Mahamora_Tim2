# API Documentation
# Mahamora Aesthetic Clinic

Version : 1.0
Base URL :
https://<project-id>.supabase.co/rest/v1/

Authentication :
- Supabase API Key
- Bearer Token (untuk endpoint yang membutuhkan login)

Content-Type :
application/json

---

# Authentication

## Login Admin

POST /auth/login

### Request

```json
{
  "username": "admin",
  "password": "admin123"
}
```

### Response Success

```json
{
  "status": true,
  "message": "Login berhasil",
  "token": "jwt_token"
}
```

### Response Failed

```json
{
  "status": false,
  "message": "Username atau Password salah"
}
```

---

# Services

## Get All Services

GET /services

### Response

```json
[
    {
        "id":1,
        "service_name":"Facial Brightening",
        "price":250000,
        "duration":"60 Menit",
        "description":"Perawatan wajah"
    }
]
```

---

## Get Service Detail

GET /services/{id}

---

## Add Service

POST /services

### Request

```json
{
    "service_name":"Acne Treatment",
    "price":300000,
    "duration":"90 Menit",
    "description":"Mengatasi jerawat",
    "image":"image_url"
}
```

---

## Update Service

PUT /services/{id}

---

## Delete Service

DELETE /services/{id}

---

# Products

## Get All Products

GET /products

---

## Get Product Detail

GET /products/{id}

---

## Add Product

POST /products

```json
{
    "product_name":"Bright Serum",
    "price":150000,
    "stock":30,
    "description":"Serum untuk mencerahkan kulit",
    "image":"image_url"
}
```

---

## Update Product

PUT /products/{id}

---

## Delete Product

DELETE /products/{id}

---

# Articles

## Get Articles

GET /articles

---

## Get Article Detail

GET /articles/{id}

---

## Add Article

POST /articles

```json
{
    "title":"Cara Merawat Kulit Berminyak",
    "content":"Isi artikel...",
    "image":"image_url"
}
```

---

## Update Article

PUT /articles/{id}

---

## Delete Article

DELETE /articles/{id}

---

# Booking

## Create Booking

POST /bookings

### Request

```json
{
    "customer_name":"Salsa",
    "phone":"08123456789",
    "email":"salsa@gmail.com",
    "service_id":3,
    "booking_date":"2026-08-10",
    "booking_time":"10:00",
    "notes":"Kulit sensitif"
}
```

### Response

```json
{
    "status":true,
    "message":"Booking berhasil dibuat"
}
```

---

## Get Booking

GET /bookings

(Admin Only)

---

## Update Booking Status

PATCH /bookings/{id}

```json
{
    "status":"Confirmed"
}
```

Status Booking

- Pending
- Confirmed
- Completed
- Cancelled

---

# Consultation

## Send Consultation

POST /consultations

```json
{
    "customer_name":"Salsa",
    "email":"salsa@gmail.com",
    "complaint":"Kulit saya sering berjerawat."
}
```

---

## Get Consultation

GET /consultations

(Admin Only)

---

## Reply Consultation

PATCH /consultations/{id}

```json
{
    "reply":"Silakan melakukan Acne Treatment terlebih dahulu."
}
```

Status Consultation

- Waiting
- Replied

---

# Dashboard

## Dashboard Statistics

GET /dashboard

Response

```json
{
    "total_products":20,
    "total_services":10,
    "total_articles":15,
    "total_bookings":80,
    "total_consultations":35
}
```

---

# Error Response

400 Bad Request

```json
{
    "status":false,
    "message":"Bad Request"
}
```

401 Unauthorized

```json
{
    "status":false,
    "message":"Unauthorized"
}
```

404 Not Found

```json
{
    "status":false,
    "message":"Data tidak ditemukan"
}
```

500 Internal Server Error

```json
{
    "status":false,
    "message":"Internal Server Error"
}
```

---

# Database Tables

| Table | Description |
|--------|-------------|
| admins | Data administrator |
| customers | Data pelanggan |
| services | Data layanan treatment |
| products | Data skincare |
| articles | Artikel kecantikan |
| bookings | Data booking treatment |
| consultations | Data konsultasi |

---

# Roles

## Admin

- Login
- Kelola Produk
- Kelola Layanan
- Kelola Artikel
- Kelola Booking
- Kelola Konsultasi
- Dashboard

---

## Customer

- Melihat Informasi Klinik
- Melihat Produk
- Melihat Layanan
- Membaca Artikel
- Booking Treatment
- Konsultasi Online

---

# API Version

v1.0

Last Update

July 2026