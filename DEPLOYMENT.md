# FX Deals Data Warehouse - Deployment Guide

## Quick Start Commands

### Using Makefile (Recommended)
```bash
# Full deployment (build + docker)
make deploy

# Run tests with coverage
make test

# Stop services
make docker-down
```

### Manual Commands
```bash
# 1. Build application
mvnw.cmd clean package

# 2. Start PostgreSQL
docker-compose up -d postgres

# 3. Start application
docker-compose up --build
```

## Testing the Application

### 1. Test with Sample Data
```bash
curl -X POST http://localhost:8080/api/deals ^
  -H "Content-Type: application/json" ^
  -d @sample-deal.json
```

### 2. Test Duplicate Prevention
Run the same command twice - second request should return 409 Conflict.

### 3. Test Validation
```bash
curl -X POST http://localhost:8080/api/deals ^
  -H "Content-Type: application/json" ^
  -d "{\"dealUniqueId\":\"\",\"fromCurrency\":\"\",\"toCurrency\":\"\",\"dealTimestamp\":null,\"dealAmount\":null}"
```

## Application URLs
- **API Endpoint**: http://localhost:8080/api/deals
- **Database**: localhost:5432 (fx_deals/fx_user/fx_password)

## Test Coverage
- **Location**: `target/site/jacoco/index.html`
- **Command**: `make coverage`

## Project Status
✅ **All Requirements Met**:
- Deal validation and persistence
- Duplicate prevention
- PostgreSQL database
- Docker deployment
- Maven build
- Comprehensive testing
- Error handling
- Logging
- Documentation
- Makefile automation

## Build Results
- **Tests**: 9 tests, 0 failures
- **Coverage**: Available in target/site/jacoco/
- **Artifact**: demo1-0.0.1-SNAPSHOT.jar