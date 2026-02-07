# Category Service

Category Service is a microservice that provides CRUD operations for managing restaurants, suppliers, and products in the system.

## Database Tables

### Restaurant Table
- **PlantId** (Long) - Primary Key, Auto-generated
- **PlantCode** (String) - Unique code for the plant, Required
- **PlantName** (String) - Name of the plant, Required
- **CreatedDate** (LocalDateTime) - Auto-generated timestamp

### Supplier Table
- **SupplierId** (Long) - Primary Key, Auto-generated
- **SupplierCode** (String) - Unique code for the supplier, Required
- **SupplierName** (String) - Name of the supplier, Required
- **CreatedDate** (LocalDateTime) - Auto-generated timestamp

### Product Table
- **ProductId** (Long) - Primary Key, Auto-generated
- **ProductCode** (String) - Unique code for the product, Required
- **ProductName** (String) - Name of the product, Required
- **CreatedDate** (LocalDateTime) - Auto-generated timestamp

## API Endpoints

### Restaurants

#### Create Restaurant
```
POST http://localhost:8086/api/restaurants
Content-Type: application/json

{
  "plantCode": "PLT001",
  "plantName": "Downtown Restaurant"
}
```

#### Get All Restaurants
```
GET http://localhost:8086/api/restaurants
```

#### Get Restaurant by ID
```
GET http://localhost:8086/api/restaurants/{id}
```

#### Update Restaurant
```
PUT http://localhost:8086/api/restaurants/{id}
Content-Type: application/json

{
  "plantCode": "PLT001",
  "plantName": "Updated Restaurant Name"
}
```

#### Delete Restaurant
```
DELETE http://localhost:8086/api/restaurants/{id}
```

### Suppliers

#### Create Supplier
```
POST http://localhost:8086/api/suppliers
Content-Type: application/json

{
  "supplierCode": "SUP001",
  "supplierName": "ABC Food Supplier"
}
```

#### Get All Suppliers
```
GET http://localhost:8086/api/suppliers
```

#### Get Supplier by ID
```
GET http://localhost:8086/api/suppliers/{id}
```

#### Update Supplier
```
PUT http://localhost:8086/api/suppliers/{id}
Content-Type: application/json

{
  "supplierCode": "SUP001",
  "supplierName": "Updated Supplier Name"
}
```

#### Delete Supplier
```
DELETE http://localhost:8086/api/suppliers/{id}
```

### Products

#### Create Product
```
POST http://localhost:8086/api/products
Content-Type: application/json

{
  "productCode": "PRD001",
  "productName": "Fresh Tomatoes"
}
```

#### Get All Products
```
GET http://localhost:8086/api/products
```

#### Get Product by ID
```
GET http://localhost:8086/api/products/{id}
```

#### Update Product
```
PUT http://localhost:8086/api/products/{id}
Content-Type: application/json

{
  "productCode": "PRD001",
  "productName": "Updated Product Name"
}
```

#### Delete Product
```
DELETE http://localhost:8086/api/products/{id}
```

## Port

Category Service runs on port **8086**.

## Database

The service uses MySQL database (category_db) for data persistence.

## Build and Run

### Build the service
```bash
mvn clean install -pl category-service -am
```

### Run the service
```bash
cd category-service
mvn spring-boot:run
```

### Build Docker image
```bash
docker build -t category-service:latest ./category-service
```

## Features

- Full CRUD operations for Restaurants, Suppliers, and Products
- Input validation using Jakarta Bean Validation
- Automatic timestamp generation for CreatedDate
- Unique constraint validation for codes
- Proper error handling with meaningful error messages
- RESTful API design
- Cross-origin resource sharing (CORS) enabled


