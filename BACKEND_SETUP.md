# Backend Connection Setup Guide

## Prerequisites

1. **Java 21+** - Already installed on your system
2. **MySQL Database** - Must be running on localhost:3306
3. **Maven** - Required to build and run the Spring Boot application

## Step-by-Step Instructions

### 1. Setup MySQL Database

1. Start MySQL service
2. Create database named `ecommerce`:
   ```sql
   CREATE DATABASE ecommerce;
   ```
3. Verify connection with the credentials in `application.properties`:
   - Username: `root`
   - Password: `klH.75384`

### 2. Install Maven (if not already installed)

1. Download Maven from: https://maven.apache.org/download.cgi
2. Extract to a folder (e.g., `C:\maven`)
3. Add Maven to PATH:
   - Press `Win + R`, type `sysdm.cpl`
   - Go to "Advanced" > "Environment Variables"
   - Add `C:\maven\bin` to PATH
   - Add `MAVEN_HOME` environment variable pointing to `C:\maven`

### 3. Start the Backend

#### Option 1: Using the Batch File (Recommended)
1. Navigate to the backend folder:
   ```
   cd C:\Users\Lenovo\Desktop\E-commerce\backend
   ```
2. Run the batch file:
   ```
   start-backend.bat
   ```

#### Option 2: Manual Start
1. Open Command Prompt or PowerShell
2. Navigate to backend folder:
   ```
   cd C:\Users\Lenovo\Desktop\E-commerce\backend
   ```
3. Run Maven:
   ```
   mvn spring-boot:run
   ```

### 4. Verify Backend is Running

The backend should start on `http://localhost:8080`

You can test it by visiting:
- Products API: `http://localhost:8080/api/products`
- Health check: `http://localhost:8080/actuator/health`

### 5. Connect Frontend

1. Make sure frontend is running on `http://localhost:3000`
2. The frontend will automatically detect the backend
3. You should see "Connected to Backend - Live Data" message

## Troubleshooting

### Common Issues

1. **Maven not found**
   - Install Maven or add to PATH
   - Use the batch file which checks for Maven

2. **Database connection failed**
   - Ensure MySQL is running
   - Verify database `ecommerce` exists
   - Check credentials in `application.properties`

3. **Port 8080 already in use**
   - Stop other services using port 8080
   - Or change port in `application.properties`

4. **Build errors**
   - Run `mvn clean install` first
   - Check for Java version compatibility

### Error Messages

- **"Connection refused"**: Backend not running
- **"Database connection failed"**: MySQL issues
- **"Maven not found"**: Maven installation needed

## Backend Configuration

The backend is configured in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=root
spring.datasource.password=klH.75384
server.port=8080
spring.servlet.cors.allowed-origins=http://localhost:3000
```

## API Endpoints

- `GET /api/products` - Get all products
- `POST /api/cart/add?productId={id}&quantity={qty}` - Add to cart
- `GET /api/cart` - Get cart items
- `PUT /api/cart/{id}?quantity={qty}` - Update cart quantity
- `DELETE /api/cart/{id}` - Remove from cart

## Support

If you encounter issues:
1. Check this guide first
2. Verify all prerequisites
3. Check the console output for specific error messages
4. Ensure MySQL and Maven are properly installed
