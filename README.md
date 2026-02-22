# 🚗 Gallerist - Car Gallery Management System

A secure car gallery management system built with Spring Boot and JWT authentication.

## 📋 Table of Contents

- [Features](#-features)
- [Technologies](#-technologies)
- [Getting Started](#-getting-started)
- [API Documentation](#-api-documentation)
- [Project Structure](#-project-structure)
- [Usage](#-usage)
- [Security](#-security)
- [Contributing](#-contributing)
- [License](#-license)

## ✨ Features

- 🔐 **JWT Authentication** - Secure user login and token-based authorization
- 🚗 **Car Management** - Add, update, delete, and list vehicles
- 👥 **Customer Management** - Customer information and account management
- 📍 **Address Management** - Multiple address support
- 💰 **Account System** - Customer account balance tracking
- 🏢 **Gallery Management** - Gallery and associated vehicles
- 💵 **Currency Integration** - Real-time currency exchange rates
- 📊 **Sales Tracking** - Sold vehicle records
- 📖 **Swagger UI** - Interactive API documentation

## 🛠 Technologies

- **Backend Framework:** Spring Boot 3
- **Security:** Spring Security + JWT
- **Database:** PostgreSQL
- **ORM:** Hibernate / JPA
- **Build Tool:** Maven
- **API Documentation:** Swagger / OpenAPI 3.0
- **Language:** Java 17
- **Lombok:** Code generation

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- PostgreSQL 12+
- Maven 3.6+

## 📖 API Documentation

After running the application, you can access the interactive API documentation:

**Swagger UI:** `http://localhost:8080/swagger-ui/index.html`

The Swagger interface provides:
- Complete API endpoint documentation
- Interactive request testing
- Request/response schemas
- JWT authentication integration

### Main Endpoints

#### Authentication
- `POST /authenticate` - User login
- `POST /register` - Register new user
- `POST /refreshToken` - Refresh access token

#### Car Management
- `GET /rest/api/car/list` - List all cars
- `POST /rest/api/car/save` - Add new car
- `PUT /rest/api/car/update/{id}` - Update car
- `DELETE /rest/api/car/delete/{id}` - Delete car

#### Customer Management
- `GET /rest/api/customer/list` - List all customers
- `POST /rest/api/customer/save` - Add new customer
- `PUT /rest/api/customer/update/{id}` - Update customer
- `DELETE /rest/api/customer/delete/{id}` - Delete customer

#### Address Management
- `GET /rest/api/address/list` - List all addresses
- `POST /rest/api/address/save` - Add new address
- `PUT /rest/api/address/update/{id}` - Update address
- `DELETE /rest/api/address/delete/{id}` - Delete address

#### Account Management
- `GET /rest/api/account/list` - List all accounts
- `POST /rest/api/account/save` - Add new account
- `PUT /rest/api/account/update/{id}` - Update account
- `DELETE /rest/api/account/delete/{id}` - Delete account

#### Gallery Management
- `POST /rest/api/gallerist/save` - Add new gallery
- `POST /rest/api/gallerist-car/save` - Add car to gallery

#### Sales Operations
- `POST /rest/api/saled-car/save` - Record car sale

#### Currency Rates
- `GET /rest/api/currency-rates` - Get current exchange rates

## 🎯 Usage

### 1. Register a User

```bash
curl -X POST http://localhost:8080/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "123456"
  }'
```

### 2. Login

```bash
curl -X POST http://localhost:8080/authenticate \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "123456"
  }'
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### 3. Make Authenticated Request

```bash
curl -X GET http://localhost:8080/rest/api/car/list \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### 4. Add New Car

```bash
curl -X POST http://localhost:8080/rest/api/car/save \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "plate": "34ABC123",
    "brand": "BMW",
    "model": "320i",
    "productionYear": 2020,
    "price": 500000,
    "currencyType": "TRY",
    "damagePrice": 0,
    "color": "Black"
  }'
```

## 🔐 Security

### JWT Token

- **Access Token:** 4 hour validity
- **Refresh Token:** 2 hour validity
- **Algorithm:** HS256

### Swagger Authentication

1. Obtain token using `/authenticate` endpoint
2. Click **Authorize** button in Swagger UI (top right)
3. Paste token without `Bearer` prefix
4. Click **Authorize** button

## 🗄️ Database Schema

The project uses `spring.jpa.hibernate.ddl-auto=update` setting. Tables are automatically created on first run.

### Database Tables

The application creates the following tables in the `gallerist` schema:

| Table | Description | Size |
|-------|-------------|------|
| **account** | Customer account and balance information | 32K |
| **address** | Customer address details | 32K |
| **car** | Vehicle inventory and details | 32K |
| **customer** | Customer information | 64K |
| **gallerist** | Gallery information | 48K |
| **gallerist_car** | Relationship between galleries and cars | 40K |
| **refresh_token** | JWT refresh tokens for authentication | 24K |
| **saled_car** | Sold vehicle records and transactions | 40K |
| **user** | System users and credentials | 32K |

All tables are created in the `gallerist` schema within the `postgres` database.

## 🤝 Contributing

1. Fork the project
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'feat: Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the [MIT License](LICENSE).

---

⭐ If you like this project, please give it a star!
