# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Spring Boot ecommerce backend application built with Java 21, Maven, and PostgreSQL. The application provides a REST API for managing products and categories in an ecommerce system.

## Development Commands

**Build and Run:**
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

**Testing:**
```bash
cd backend
mvn test
mvn clean test
```

**Package Application:**
```bash
cd backend
mvn clean package
```

## Architecture

### Core Structure
- **Package Structure**: `com.springdream.ecommerce`
- **Main Application**: `EcommerceBackendApplication.java`
- **Port**: 8080
- **API Base Path**: `/api`

### Key Components

**Entities:**
- `Product` - Main product entity with support for both regular products and mockups
- `Category` - Product categorization 
- `ProductImage` - Associated product images

**Controllers:**
- `ProductController` - Product CRUD and search operations (`/api/products`)
- `CategoryController` - Category management (`/api/categories`)

**Services:**
- `ProductService` - Business logic for products
- `CategoryService` - Business logic for categories

**DTOs:**
- `ProductDTO`, `CategoryDTO`, `ProductImageDTO` - Data transfer objects

### Database
- **PostgreSQL** via Aiven cloud service
- **JPA/Hibernate** for ORM with `ddl-auto=update`
- **Initial Data**: Loaded via `data.sql`

### External Integrations
- **Swagger/OpenAPI**: Available at `/swagger-ui.html`
- **RabbitMQ**: CloudAMQP for messaging
- **Backblaze B2**: S3-compatible storage for images

### Key Features
- Product mockup vs regular product distinction
- Category-based product filtering  
- Product search by title
- Slug-based product URLs
- Image management through ProductImage entities
- Soft delete functionality

## Important Notes

- All working directory commands should be executed from the `backend/` directory
- Database credentials are configured in `application.properties` (Aiven PostgreSQL)
- The application uses Lombok for boilerplate reduction
- API documentation is auto-generated via SpringDoc OpenAPI