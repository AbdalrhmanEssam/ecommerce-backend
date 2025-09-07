
# E-Commerce Backend

## Description
E-Commerce Backend is a Spring Boot-based REST API designed to serve as the backend for an e-commerce platform. It provides endpoints for user authentication, product management, order processing, and more. The project is built with Java 21, Spring Boot, and integrates with a Microsoft SQL Server database.

---

## Entity Relationship Diagram (ERD)
Below is the ERD schema for the database structure:

```
+------------------+       +------------------+       +------------------+
|     Users        |       |    Products      |       |     Orders       |
+------------------+       +------------------+       +------------------+
| id (PK)          |       | id (PK)          |       | id (PK)          |
| username         |       | name             |       | user_id (FK)     |
| email            |       | description      |       | product_id (FK)  |
| password         |       | price            |       | quantity         |
| role             |       | stock            |       | total_price      |
+------------------+       +------------------+       +------------------+
                                |
                                |
                                v
                        +------------------+
                        |  Categories      |
                        +------------------+
                        | id (PK)          |
                        | name             |
                        | description      |
                        +------------------+
```

- **Users**: Stores user information, including authentication details.
- **Products**: Stores product details such as name, description, price, and stock.
- **Orders**: Tracks user orders, including product details and quantities.
- **Categories**: Categorizes products for better organization.

---

## API Documentation

### Authentication Endpoints
| Method | Endpoint         | Description                  | Request Body                                                                 |
|--------|------------------|------------------------------|------------------------------------------------------------------------------|
| POST   | `/auth/register` | Register a new user          | `{ "username": "string", "email": "string", "password": "string" }`          |
| POST   | `/auth/login`    | Log in and receive a JWT     | `{ "email": "string", "password": "string" }`                                |
| POST   | `/auth/verify`   | Verify a user's email        | `{ "email": "string", "verificationCode": "string" }`                        |
| POST   | `/auth/forgot`   | Request a password reset     | `{ "email": "string" }`                                                     |
| POST   | `/auth/reset`    | Reset a user's password      | `{ "email": "string", "newPassword": "string", "resetToken": "string" }`     |

---

### Product Endpoints
| Method | Endpoint         | Description                  | Request Body                                                                 |
|--------|------------------|------------------------------|------------------------------------------------------------------------------|
| GET    | `/product`       | Retrieve all products        | N/A                                                                          |
| GET    | `/product/{id}`  | Retrieve a product by ID     | N/A                                                                          |
| POST   | `/product`       | Add a new product            | `{ "name": "string", "description": "string", "price": "number", "stock": "number" }` |
| PUT    | `/product/{id}`  | Update a product by ID       | `{ "name": "string", "description": "string", "price": "number", "stock": "number" }` |
| DELETE | `/product/{id}`  | Delete a product by ID       | N/A                                                                          |

---

### Order Endpoints
| Method | Endpoint         | Description                  | Request Body                                                                 |
|--------|------------------|------------------------------|------------------------------------------------------------------------------|
| GET    | `/order`         | Retrieve all orders for user | N/A                                                                          |
| POST   | `/order`         | Place a new order            | `{ "productId": "number", "quantity": "number" }`                            |

---

## Setup Instructions
Follow these steps to set up and run the project locally:

1. **Clone the Repository**:
   ```bash
   git clone <repository-url>
   cd ecommerce-backend
   ```

2. **Configure the Database**:
   - Ensure you have Microsoft SQL Server installed and running.
   - Update the database connection details in 

application.properties

:
     ```properties
     spring.datasource.username=<your-database-username>
     spring.datasource.password=<your-database-password>
     spring.datasource.url=jdbc:sqlserver://<your-database-host>;databaseName=<your-database-name>;encrypt=true;trustServerCertificate=true
     ```

3. **Insert Dummy Data (Optional)**:
   - Use the 

insertDummyDevData.sql

 script to populate the database with sample data:
     ```bash
     sqlcmd -S <server-name> -d <database-name> -U <username> -P <password> -i insertDummyDevData.sql
     ```

4. **Build the Project**:
   - Use Maven Wrapper to build the project:
     ```bash
     ./mvnw clean install
     ```

5. **Run the Application**:
   - Start the Spring Boot application:
     ```bash
     ./mvnw spring-boot:run
     ```

6. **Access the API**:
   - The API will be available at [`http://localhost:8080`](http://localhost:8080).

---

## Contributor Guidelines
We welcome contributions to improve this project! To contribute:

1. Fork the repository.
2. Create a new branch for your feature or bug fix:
   ```bash
   git checkout -b feature/your-feature-name
   ```
3. Commit your changes with clear and concise messages:
   ```bash
   git commit -m "Add feature: your-feature-name"
   ```
4. Push your branch to your fork:
   ```bash
   git push origin feature/your-feature-name
   ```
5. Open a pull request to the main repository.

Please ensure your code adheres to the existing style and includes appropriate tests.

---

## License
This project is licensed under the Apache License 2.0. See the [LICENSE](http://www.apache.org/licenses/LICENSE-2.0) file for details.
```
