# FX Deals Data Warehouse

A Spring Boot application for processing and storing FX (Foreign Exchange) deals for Bloomberg data warehouse analysis.

## Features

- **Deal Processing**: Accept and validate FX deal details
- **Duplicate Prevention**: Ensures no duplicate deals are imported
- **Data Validation**: Comprehensive validation of deal structure and format
- **Error Handling**: Proper exception handling with detailed error messages
- **Logging**: Comprehensive logging for monitoring and debugging
- **Database Persistence**: PostgreSQL database with JPA/Hibernate
- **REST API**: RESTful endpoints for deal submission
- **Unit Testing**: Comprehensive test coverage with JaCoCo
- **Docker Support**: Complete containerization with Docker Compose

## Deal Structure

Each deal contains the following fields:
- **Deal Unique ID**: Unique identifier for the deal
- **From Currency**: ISO currency code (3 characters) - ordering currency
- **To Currency**: ISO currency code (3 characters)
- **Deal Timestamp**: When the deal occurred
- **Deal Amount**: Amount in ordering currency (positive decimal)

## API Endpoints

### Create Deal
```
POST /api/deals
Content-Type: application/json

{
  "dealUniqueId": "DEAL001",
  "fromCurrency": "USD",
  "toCurrency": "EUR",
  "dealTimestamp": "2024-01-15T10:30:00",
  "dealAmount": 1000.50
}
```

**Success Response (201 Created):**
```json
{
  "success": true,
  "message": "Deal created successfully",
  "dealId": 1,
  "dealUniqueId": "DEAL001"
}
```

**Error Responses:**
- **400 Bad Request**: Validation errors
- **409 Conflict**: Duplicate deal ID
- **500 Internal Server Error**: System errors

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+
- Docker & Docker Compose

### Using Makefile (Recommended)

1. **Build and Deploy**:
   ```bash
   make deploy
   ```

2. **Run Tests with Coverage**:
   ```bash
   make test
   ```

3. **Stop Services**:
   ```bash
   make docker-down
   ```

### Manual Setup

1. **Start Database**:
   ```bash
   docker-compose up -d postgres
   ```

2. **Build Application**:
   ```bash
   ./mvnw clean package
   ```

3. **Run Application**:
   ```bash
   ./mvnw spring-boot:run
   ```

### Testing the API

Use the provided sample file:
```bash
curl -X POST http://localhost:8080/api/deals \
  -H "Content-Type: application/json" \
  -d @sample-deal.json
```

## Database Schema

The application creates a `deals` table with the following structure:
- `id` (BIGINT, Primary Key, Auto-increment)
- `deal_unique_id` (VARCHAR, Unique, Not Null)
- `from_currency` (VARCHAR(3), Not Null)
- `to_currency` (VARCHAR(3), Not Null)
- `deal_timestamp` (TIMESTAMP, Not Null)
- `deal_amount` (DECIMAL(19,4), Not Null)
- `created_at` (TIMESTAMP, Not Null)

## Validation Rules

- **Deal Unique ID**: Required, must be unique
- **Currency Codes**: Required, exactly 3 characters, converted to uppercase
- **Deal Timestamp**: Required, valid ISO datetime
- **Deal Amount**: Required, must be positive number
- **Duplicate Prevention**: System rejects deals with existing unique IDs

## Error Handling

- **Validation Errors**: Detailed field-level validation messages
- **Duplicate Deals**: Clear error message with conflicting deal ID
- **System Errors**: Generic error message with detailed logging
- **No Rollback**: Successfully processed deals remain in database

## Testing

Run tests with coverage report:
```bash
make coverage
```

View coverage report: `target/site/jacoco/index.html`

## Configuration

### Database Configuration
- **URL**: `jdbc:postgresql://localhost:5432/fx_deals`
- **Username**: `fx_user`
- **Password**: `fx_password`

### Application Configuration
- **Port**: 8080
- **Logging Level**: INFO (DEBUG for web requests)
- **JPA**: Show SQL enabled for development

## Docker Services

- **PostgreSQL**: Port 5432
- **Application**: Port 8080

## Project Structure

```
src/
├── main/java/com/example/demo/
│   ├── controller/     # REST controllers
│   ├── dto/           # Data transfer objects
│   ├── entity/        # JPA entities
│   ├── exception/     # Custom exceptions
│   ├── repository/    # Data repositories
│   └── service/       # Business logic
└── test/              # Unit and integration tests
```

## Available Make Commands

- `make build` - Build the application
- `make test` - Run tests
- `make run` - Run locally
- `make docker-up` - Start Docker services
- `make docker-down` - Stop Docker services
- `make deploy` - Full build and deploy
- `make coverage` - Generate test coverage report
- `make clean` - Clean build artifacts

## Technology Stack

- **Java 17**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**
- **Docker**
- **JUnit 5**
- **Mockito**
- **JaCoCo** (Code Coverage)

## Logging

The application provides comprehensive logging:
- **INFO**: Deal processing events
- **WARN**: Validation failures and duplicates
- **ERROR**: System errors and exceptions
- **DEBUG**: Detailed web request/response logging