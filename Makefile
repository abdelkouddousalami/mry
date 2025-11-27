.PHONY: build test run clean docker-up docker-down

# Build the application
build:
	./mvnw clean package -DskipTests

# Run tests with coverage
test:
	./mvnw test jacoco:report

# Run the application locally
run:
	./mvnw spring-boot:run

# Clean build artifacts
clean:
	./mvnw clean

# Start Docker services
docker-up:
	docker-compose up -d postgres
	timeout /t 10
	docker-compose up --build

# Stop Docker services
docker-down:
	docker-compose down

# Full deployment (build + docker)
deploy: build docker-up

# Run tests and generate coverage report
coverage: test
	@echo "Coverage report generated in target/site/jacoco/index.html"