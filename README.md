# E-commerce Web Application

A full-stack e-commerce application for an electronics store built with React.js frontend and Spring Boot backend. The application features a modern, responsive design with product browsing, shopping cart functionality, and admin management capabilities.

## Project Overview

This e-commerce platform is designed for selling electronics and computer-related products. It includes a customer-facing storefront with product listings, shopping cart, and checkout functionality, as well as an admin panel for managing products and orders.

## Current Status

- ✅ Frontend: Running on http://localhost:3000
- ✅ Backend: Configured with H2 in-memory database (no MySQL required)
- ✅ Admin Panel: Available at http://localhost:3000/admin
- ✅ Product Cards: Enhanced with attractive styling and animations
- ✅ Cart Functionality: Add to cart and navigate to cart page
- ✅ Hero Section: Centered content with stats display
- ✅ Responsive Design: Mobile-friendly layout

## Tech Stack

### Frontend
- React.js with TypeScript
- Bootstrap 5
- React Router
- Axios for API calls

### Backend
- Spring Boot 3.2.5
- Spring Data JPA
- Spring Security (Basic Authentication)
- MySQL 8.0

### Database
- H2 In-Memory Database (currently configured for easy setup)
- MySQL 8.0 (alternative option with Docker)

## Features

### Customer Features
- **Product Browsing**: Browse electronics products with attractive card-based layout
- **Product Search**: Search functionality for finding specific products
- **Shopping Cart**: Add, remove, and update product quantities in cart
- **Cart Navigation**: Automatic navigation to cart page after adding items
- **Product Details**: View product information, pricing, and ratings
- **Category Filtering**: Filter products by category
- **Computer-Related Images**: Product images focused on computer/electronics theme

### Admin Features
- **Admin Dashboard**: Comprehensive admin panel for store management
- **Product Management**: Add, edit, and delete products
- **Order Management**: View and manage customer orders
- **Statistics Dashboard**: View store statistics and analytics
- **User Management**: Manage customer accounts

### UI/UX Features
- **Modern Design**: Clean, modern interface with white and blue color scheme
- **Responsive Layout**: Mobile-friendly design using Bootstrap 5
- **Smooth Animations**: Hover effects and transitions for better user experience
- **Centered Hero Section**: Hero content perfectly centered with stats display
- **Attractive Product Cards**: Enhanced styling with gradients, shadows, and animations
- **Interactive Elements**: Hover effects on buttons, cards, and navigation
- **Loading States**: Proper loading indicators for better UX

## Setup Instructions

### Prerequisites
- Node.js (v16 or higher)
- Java 17 or higher
- Maven (for building backend)
- Git

### Quick Start (Current Configuration)

The application is currently configured with H2 in-memory database for easy setup without requiring MySQL installation.

#### 1. Clone the Repository
```bash
git clone <repository-url>
cd E-commerce
```

#### 2. Start Backend Server
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

#### 3. Start Frontend Development Server
```bash
cd frontend
npm install
npm start
```

The frontend will start on `http://localhost:3000`

### Alternative Setup with MySQL

If you prefer to use MySQL instead of H2 database:

#### 1. Install Docker and Docker Compose

#### 2. Start MySQL Database
```bash
docker-compose up -d
```

This will start a MySQL container with:
- Database: `ecommerce`
- Username: `root`
- Password: `klH.75384`
- Port: `3306`

#### 3. Update Backend Configuration
Modify `backend/src/main/resources/application.properties` to use MySQL instead of H2:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=root
spring.datasource.password=klH.75384
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

#### 4. Start Backend and Frontend
Follow steps 2-3 from Quick Start above.

## API Endpoints

### Products
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create new product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Cart
- `GET /api/cart` - Get cart items
- `POST /api/cart/add?productId={id}&quantity={qty}` - Add item to cart
- `PUT /api/cart/{itemId}?quantity={qty}` - Update item quantity
- `DELETE /api/cart/{itemId}` - Remove item from cart

## Admin Credentials

### Admin Login Credentials

To access the admin panel, use the following credentials:

**Username:** `admin`  
**Password:** `admin123`

### Admin Panel Access

1. Navigate to: `http://localhost:3000/admin`
2. Enter the admin credentials above
3. You will be redirected to the admin dashboard

### Admin Panel Features

- **Dashboard Overview**: View store statistics and performance metrics
- **Product Management**: Add, edit, and delete products
- **Order Management**: View and process customer orders
- **User Management**: Manage customer accounts and permissions
- **Analytics**: View sales data and customer insights

### Security Notes

- Admin credentials are configured in `backend/src/main/resources/application.properties`
- Currently using Basic Authentication (for development)
- For production, consider implementing JWT or OAuth2
- Never commit real credentials to version control
- Change default credentials before deploying to production

### Current Authentication Configuration

```properties
spring.security.user.name=admin
spring.security.user.password=admin123
```

### API Authentication

For API calls that require authentication:

```bash
# Using curl
curl -u admin:admin123 http://localhost:8080/api/admin/stats

# Using Axios in React
axios.get('http://localhost:8080/api/admin/stats', {
  headers: {
    'Authorization': 'Basic ' + btoa('admin:admin123')
  }
})
```

## Sample Data

The application automatically initializes with sample products on first startup:
- Laptop Pro - $999.99
- Wireless Mouse - $29.99
- Mechanical Keyboard - $79.99
- USB-C Hub - $49.99
- Webcam HD - $59.99
- Monitor Stand - $39.99
- Phone Holder - $19.99
- Desk Lamp - $34.99

## Application URLs

### Frontend
- **Main Store**: http://localhost:3000
- **Admin Panel**: http://localhost:3000/admin
- **Cart Page**: http://localhost:3000/cart
- **Login Page**: http://localhost:3000/login

### Backend
- **API Base URL**: http://localhost:8080
- **Products API**: http://localhost:8080/api/products
- **Cart API**: http://localhost:8080/api/cart
- **Admin API**: http://localhost:8080/api/admin
- **H2 Console** (if enabled): http://localhost:8080/h2-console

## Project Structure

```
E-commerce/
|-- backend/
|   |-- src/main/java/com/ecommerce/backend/
|   |   |-- config/
|   |   |-- controller/
|   |   |-- model/
|   |   |-- repository/
|   |   |-- service/
|   |   |-- EcommerceBackendApplication.java
|   |-- src/main/resources/
|   |   |-- application.properties
|   |-- pom.xml
|-- frontend/
|   |-- src/
|   |   |-- components/
|   |   |-- App.tsx
|   |   |-- index.tsx
|   |-- package.json
|-- docker-compose.yml
|-- README.md
```

## Design Features

- **Color Scheme**: White background with blue accent color (#0066cc)
- **Logo**: Movantech brand with gradient styling
- **Navigation**: Clean navbar with logo, cart icon, and admin login
- **Product Cards**: Modern card layout with gradients, shadows, and hover effects
- **Hero Section**: Centered content with stats display (500+ Products, 100+ Partners, 10+ Years)
- **Responsive**: Mobile-friendly design using Bootstrap 5
- **Interactions**: Smooth transitions and hover effects throughout
- **Computer-Related Images**: Product images focused on electronics theme

## Development

### Adding New Products
Products can be added via the API or by modifying the `DataInitializer.java` file.

### Customizing Styles
- Main styles: `frontend/src/App.css`
- Component-specific styles: `frontend/src/components/*.css`
- Theme colors are defined in the CSS files

### Database Configuration
Database settings can be modified in `backend/src/main/resources/application.properties`

**Current H2 Configuration:**
```properties
spring.datasource.url=jdbc:h2:mem:ecommerce;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

**MySQL Configuration (Alternative):**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=root
spring.datasource.password=klH.75384
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

## Troubleshooting

### Common Issues

1. **Database Connection Error (H2)**
   - Ensure backend is running on port 8080
   - Check application.properties for H2 configuration
   - Verify H2 dependency is in pom.xml
   - Try accessing H2 console at http://localhost:8080/h2-console

2. **Database Connection Error (MySQL)**
   - Ensure Docker is running
   - Check if MySQL container is up: `docker ps`
   - Verify database credentials in application.properties
   - Ensure MySQL service is running

3. **CORS Issues**
   - Backend is configured to allow requests from `http://localhost:3000`
   - Make sure frontend is running on port 3000
   - Check CORS configuration in application.properties

4. **Port Conflicts**
   - Backend uses port 8080
   - Frontend uses port 3000
   - MySQL uses port 3306
   - If ports are in use, modify in application.properties or package.json

5. **Maven Build Errors**
   - Ensure JAVA_HOME is set correctly
   - Verify Java version (17+ required)
   - Try running `mvn clean install` before `mvn spring-boot:run`
   - Check for dependency conflicts

6. **Frontend Build Errors**
   - Ensure Node.js is installed (v16+)
   - Delete node_modules and run `npm install` again
   - Check for dependency conflicts in package.json

### Logs
- Backend logs: Console output when running `mvn spring-boot:run`
- Frontend logs: Browser developer console

## License

This project is for educational purposes.
