# Employee Management System (EMS)

A robust Spring Boot-based REST API for managing employee data with authentication, authorization, and validation features.

## 📋 Project Overview

The Employee Management System is a modern Java web application built with Spring Boot that provides comprehensive employee lifecycle management capabilities. It features secure JWT-based authentication, role-based access control, and integrates with MySQL for persistent data storage.

**Version:** 1.0.0  
**Java Version:** 17  
**Spring Boot:** 3.1.5

---

## 🎯 Key Features

- **REST API**: Comprehensive RESTful endpoints for employee CRUD operations
- **Authentication & Authorization**: JWT token-based authentication with Spring Security
- **Data Validation**: Request validation using Spring Validation framework
- **Database Persistence**: MySQL integration with JPA/Hibernate ORM
- **Lombok Integration**: Reduced boilerplate code with automatic getters, setters, and constructors
- **Debug Logging**: Detailed logging for security and application events
- **Timezone Support**: UTC-based date/time handling with proper Jackson serialization

---

## 🛠️ Tech Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| **Framework** | Spring Boot | 3.1.5 |
| **Language** | Java | 17 |
| **Build Tool** | Maven | 3.x |
| **Database** | MySQL | 8.0+ |
| **ORM** | Hibernate/JPA | Spring Data JPA |
| **Security** | Spring Security | 3.1.5 |
| **JWT** | JJWT | 0.11.5 |
| **Code Generation** | Lombok | Latest |
| **IDE** | Eclipse | Latest |

---

## 📦 Dependencies

### Core Spring Boot Starters
- `spring-boot-starter-web` - Web and REST API support
- `spring-boot-starter-data-jpa` - Data persistence with Hibernate
- `spring-boot-starter-security` - Authentication and authorization
- `spring-boot-starter-validation` - Request validation

### Database
- `mysql-connector-java:8.0.33` - MySQL JDBC driver

### JWT Authentication
- `jjwt-api:0.11.5` - JWT API
- `jjwt-impl:0.11.5` - JWT implementation
- `jjwt-jackson:0.11.5` - JWT Jackson integration

### Utilities
- `lombok` - Boilerplate code reduction

---

## ⚙️ Configuration

### Application Properties
The application is configured via `application.properties` file:

#### Server Configuration
```properties
server.port=8080
```

#### Database Configuration
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ems_db
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Hibernate/JPA Configuration
spring.jpa.hibernate.ddl-auto=create
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
spring.jpa.properties.hibernate.format_sql=true
```

#### JWT Configuration
```properties
jwt.secret=MySuperSecretKeyForJWTTokenGenerationThatIsAtLeast32CharsLong2024
jwt.expiration=86400000  # 24 hours in milliseconds
```

#### Logging Configuration
```properties
logging.level.org.springframework.security=DEBUG
logging.level.com.example.ems=DEBUG
```

#### Date/Time Serialization
```properties
spring.jackson.serialization.write-dates-as-timestamps=false
spring.jackson.time-zone=UTC
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher
- Eclipse IDE (optional, but recommended)

### Installation Steps

1. **Clone/Download the Project**
   ```bash
   # Navigate to project directory
   cd ems
   ```

2. **Create MySQL Database**
   ```sql
   CREATE DATABASE ems_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

3. **Update Database Credentials** (if different from defaults)
   Edit `application.properties`:
   ```properties
   spring.datasource.username=your_mysql_user
   spring.datasource.password=your_mysql_password
   ```

4. **Build the Project**
   ```bash
   mvn clean install
   ```

5. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```
   
   Or using Java directly:
   ```bash
   java -jar target/ems-1.0.0.jar
   ```

6. **Verify the Application**
   - Server runs on `http://localhost:8080`
   - Check logs for successful startup messages

---

## 📡 API Endpoints

### Authentication Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and get JWT token |
| POST | `/api/auth/logout` | Logout user |

### Employee Management Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| POST | `/api/employees` | Create new employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

---

## 🔐 Security

### JWT Authentication
- Tokens are generated upon successful login with 24-hour expiration
- Include token in Authorization header: `Authorization: Bearer <token>`
- Spring Security validates tokens on protected endpoints

### Password Security
- Passwords are encoded using Spring Security's BCrypt encoder
- Never store plaintext passwords

### CORS Configuration
Configure CORS in your application as needed for frontend integration

---

## 📁 Project Structure

```
ems/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/ems/
│   │   │       ├── controller/       # REST Controllers
│   │   │       ├── service/          # Business Logic
│   │   │       ├── repository/       # Data Access Layer
│   │   │       ├── entity/           # JPA Entities
│   │   │       ├── dto/              # Data Transfer Objects
│   │   │       ├── security/         # Security Configuration
│   │   │       └── config/           # Application Configuration
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml                           # Maven Configuration
└── README.md                         # This file
```

---

## 🧪 Testing

### Using Postman
1. **Register a User**
   - POST to `http://localhost:8080/api/auth/register`
   - Body: `{"email": "user@example.com", "password": "password123"}`

2. **Login**
   - POST to `http://localhost:8080/api/auth/login`
   - Body: `{"email": "user@example.com", "password": "password123"}`
   - Response contains JWT token

3. **Access Protected Endpoints**
   - Add header: `Authorization: Bearer <your_jwt_token>`
   - Make requests to employee endpoints

### Using cURL
```bash
# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"user@example.com","password":"password123"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@example.com","password":"password123"}'

# Get Employees (with token)
curl -X GET http://localhost:8080/api/employees \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

---

## 🔧 Configuration Details

### Database Auto-Creation
Set `spring.jpa.hibernate.ddl-auto` to:
- `create` - Drop and recreate tables (development)
- `update` - Update existing schema (development/testing)
- `validate` - Validate schema without changes (production)
- `none` - No action (production)

### Logging Levels
Adjust logging in `application.properties`:
```properties
logging.level.root=INFO
logging.level.org.springframework.security=DEBUG
logging.level.com.example.ems=DEBUG
```

### Date Format in API Responses
Responses use ISO-8601 format (e.g., `2024-01-15T10:30:00Z`) due to Jackson configuration

---

## 📋 Entity Model Example

The system manages Employee entities with properties such as:
- Employee ID (auto-generated)
- Name
- Email (unique)
- Department
- Salary
- Position
- Hire Date
- Status (Active/Inactive)

---

## ⚠️ Important Notes

### Security Considerations
1. **Change JWT Secret** in production:
   ```properties
   jwt.secret=your-very-long-secure-random-key-at-least-32-characters
   ```

2. **Update Database Credentials**:
   ```properties
   spring.datasource.username=prod_user
   spring.datasource.password=strong_secure_password
   ```

3. **Use HTTPS** in production

4. **SSL Configuration**: Set `useSSL=true` in production:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/ems_db?useSSL=true
   ```

### Development vs Production
| Setting | Development | Production |
|---------|-------------|-----------|
| `ddl-auto` | create/update | validate/none |
| `show-sql` | true | false |
| `jwt.secret` | Simple key | Complex 32+ char key |
| SSL | false | true |
| Log Level | DEBUG | INFO |

---

## 🐛 Troubleshooting

### Database Connection Issues
```
Error: Communications link failure
```
**Solution:**
- Verify MySQL is running
- Check connection URL and credentials in `application.properties`
- Ensure database `ems_db` exists

### JWT Token Invalid
```
Error: JWT expired or invalid token
```
**Solution:**
- Verify token is passed correctly in Authorization header
- Check JWT secret matches between token generation and validation
- Token expires in 24 hours; login again if expired

### Port Already in Use
```
Error: Port 8080 already in use
```
**Solution:**
- Change port in `application.properties`: `server.port=8081`
- Or kill existing process using port 8080

### Hibernate DDL Errors
```
Error: Table already exists
```
**Solution:**
- Set `spring.jpa.hibernate.ddl-auto=drop-and-create` temporarily
- Then revert to `update` for safety

---

## 📚 Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Guide](https://spring.io/projects/spring-security)
- [Spring Data JPA Reference](https://spring.io/projects/spring-data-jpa)
- [JJWT GitHub](https://github.com/jwtk/jjwt)
- [Lombok Documentation](https://projectlombok.org/)
- [Hibernate ORM Guide](https://hibernate.org/)

---

## 🤝 Contributing

1. Create a feature branch
2. Make your changes
3. Write/update tests
4. Submit a pull request

---

## 📝 License

This project is licensed under the MIT License - see LICENSE file for details.

---

## 👤 Author & Support

**Project:** Employee Management System (EMS)  
**Version:** 1.0.0  
**Last Updated:** 2024

For issues, questions, or suggestions, please create an issue in the project repository.

---

## ✅ Checklist for Deployment

- [ ] Change JWT secret in production
- [ ] Update database credentials
- [ ] Enable SSL/HTTPS
- [ ] Set `ddl-auto` to `validate`
- [ ] Change logging levels to INFO
- [ ] Configure CORS for frontend domain
- [ ] Set up database backups
- [ ] Configure monitoring and alerting
- [ ] Review security configurations
- [ ] Test all API endpoints in production environment

---

**Happy Coding! 🚀**
