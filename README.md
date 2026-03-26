# Inventory Service

Microservice responsible for managing the product catalog and stock levels.

## 🚀 Features
- **Product Management**: Exposes product data via Spring Data REST.
- **Real-time Inventory**: Tracks product prices and quantities.
- **Eureka Integration**: Enables discovery for the Billing Service.

## 📡 API Endpoints
- `GET /products`: List all products.
- `GET /products/{id}`: Get product information.
