# Farmer Cooperative Management System

A comprehensive digital platform for managing farmer cooperatives, built with Java Spring Boot, Thymeleaf, and MySQL.

## Features

### Core Modules
- **User Management** - Role-based authentication (Admin/Member)
- **Membership Module** - Member registration and profile management
- **Contribution Tracking** - Financial and resource contribution management
- **Asset Management** - Shared equipment and resource booking
- **Event Management** - Workshop, training, and meeting organization
- **Report Module** - Financial and participation reporting

### Key Capabilities
- Secure login and registration
- Member contribution tracking
- Asset booking system with conflict detection
- Event scheduling and management
- Admin dashboard for oversight
- RESTful API endpoints
- Responsive web interface

## Technology Stack

- **Backend**: Java 17, Spring Boot 3.5.7
- **Frontend**: Thymeleaf, Bootstrap 5
- **Database**: MySQL 8.0
- **Security**: Spring Security
- **Build Tool**: Maven

## Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## Setup Instructions

### 1. Database Setup
```sql
CREATE DATABASE farmer_cooperative;
CREATE USER 'farmer_user'@'localhost' IDENTIFIED BY 'password';
GRANT ALL PRIVILEGES ON farmer_cooperative.* TO 'farmer_user'@'localhost';
FLUSH PRIVILEGES;
```

### 2. Application Configuration
Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/farmer_cooperative
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Build and Run
```bash
# Clone the repository
git clone <repository-url>
cd farmer

# Build the application
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will be available at `http://localhost:8080`

## Default Users

The system creates default users on first startup:

- **Admin**: username: `admin`, password: `admin123`
- **Member**: username: `john`, password: `member123`

## API Endpoints

### User Management
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Contributions
- `GET /api/contributions` - Get all contributions
- `POST /api/contributions` - Create contribution
- `GET /api/contributions/total` - Get total contributions

### Assets
- `GET /api/assets` - Get all assets
- `GET /api/assets/available` - Get available assets
- `GET /api/assets/{id}` - Get asset by ID
- `POST /api/assets` - Create asset
- `PUT /api/assets/{id}` - Update asset
- `DELETE /api/assets/{id}` - Delete asset

## Web Interface

### Member Features
- Dashboard with overview
- Personal contribution tracking
- Asset booking system
- Event viewing and registration

### Admin Features
- All member features plus:
- User management
- Asset management
- Event management
- Booking approval system
- Financial reporting

## Database Schema

### Main Tables
- `users` - User accounts and roles
- `contributions` - Member contributions
- `assets` - Shared resources
- `bookings` - Asset reservations
- `events` - Cooperative events
- `user_events` - Event participation

## Security Features

- Password encryption using BCrypt
- Role-based access control
- CSRF protection
- Session management
- Input validation

## Development

### Project Structure
```
src/
├── main/
│   ├── java/com/example/farmer/
│   │   ├── api/          # REST API controllers
│   │   ├── config/       # Configuration classes
│   │   ├── controller/   # Web controllers
│   │   ├── entity/       # JPA entities
│   │   ├── repository/   # Data repositories
│   │   └── service/      # Business logic
│   └── resources/
│       ├── templates/    # Thymeleaf templates
│       └── application.properties
```

### Adding New Features
1. Create entity classes in `entity/` package
2. Add repository interfaces in `repository/` package
3. Implement business logic in `service/` package
4. Create web controllers in `controller/` package
5. Add API endpoints in `api/` package
6. Create Thymeleaf templates in `templates/`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License.