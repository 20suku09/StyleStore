# StyleStore

StyleStore is a fashion e-commerce web application built with Java Servlets, JSP and MySQL, following the MVC architecture with a DAO layer.

## About the Project

StyleStore allows users to browse fashion products, search and filter them, manage their shopping cart, place orders and manage their profiles.

It follows the MVC (Model-View-Controller) architecture and uses the DAO pattern to separate database operations from business logic.

## Features

- User registration, login and logout (passwords hashed using PBKDF2)
- View and update user profile
- Featured products and shop-by-category sections on the home page
- Size-based product variants
- Home page and product listing
- Search, filtering (category, brand, price and size), sorting and pagination
- Product details with size selection
- Shopping cart: add, update, remove and clear items
- Checkout with delivery details and Cash on Delivery
- Stock check and stock update when an order is placed
- Order confirmation, order history and order details

## Screenshots

### Home Page
![Home Page](screenshots/1.png)

### Shop by Category
![Shop by Category](screenshots/2.png)

### Featured Products
![Featured Products](screenshots/3.png)

### Product Listing and Filters
![Product Listing and Filters](screenshots/4.png)

### Login
![Login](screenshots/5.png)

### Shopping Cart
![Shopping Cart](screenshots/6.png)

### Checkout: Delivery Details
![Checkout: Delivery Details](screenshots/7.png)

### Checkout: Payment Method
![Checkout: Payment Method](screenshots/8.png)

### My Orders
![My Orders](screenshots/9.png)

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Backend | Jakarta Servlet 6.0, JSP, JSTL 3.0 |
| Frontend | HTML, CSS, JavaScript, JSP |
| Database | MySQL (Connector/J 8.4.0) |
| Build | Maven (WAR packaging) |
| Server | Apache Tomcat 10.1 or later |
| Tools | Eclipse IDE, Git and GitHub |

## Project Structure

```text
StyleStore/
├── .gitignore
├── README.md
├── pom.xml
├── screenshots/
│   ├── 1.png
│   ├── 2.png
│   ├── 3.png
│   ├── 4.png
│   ├── 5.png
│   ├── 6.png
│   ├── 7.png
│   ├── 8.png
│   └── 9.png
└── src/
    ├── main/
    │   ├── java/com/stylestore/
    │   │   ├── controller/    # Servlets
    │   │   ├── dao/           # DAO interfaces
    │   │   │   └── impl/      # JDBC implementations
    │   │   ├── model/         # Entity classes
    │   │   └── util/          # Database connection
    │   ├── resources/         # Database configuration
    │   └── webapp/
    │       ├── assets/        # CSS and images
    │       └── WEB-INF/views/ # JSP pages
    └── test/
```

## Getting Started

### Prerequisites

- JDK 21
- Apache Maven
- MySQL Server
- Apache Tomcat 10.1+
- Eclipse IDE for Enterprise Java (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/20suku09/StyleStore.git

cd StyleStore
```

### 2. Set Up the Database

Create a database named `fashion_store`:

```sql
CREATE DATABASE fashion_store;
```

The application uses the following tables:

- users
- categories
- products
- product_images
- product_variants
- cart
- cart_items
- orders
- order_items

**Note:** The SQL schema script is not yet included in this repository. The required tables must be created before running the application.

### 3. Configure the Database Connection

Create a file named `db.properties` inside:

`src/main/resources/db.properties`

Add your local MySQL credentials:

```properties
db.url=jdbc:mysql://localhost:3306/fashion_store
db.username=your_username
db.password=your_password
```

Keep your database credentials private. Do not upload `db.properties` to GitHub.

### 4. Build and Run

**Using Maven:**

```bash
mvn clean package
```

Deploy the generated WAR file from the `target` directory to Apache Tomcat and start the server.

**Using Eclipse:**

1. Import the project as an Existing Maven Project.
2. Configure Apache Tomcat 10.1+.
3. Add the StyleStore project to the Tomcat server.
4. Start the server.

Open the application:

http://localhost:8080/StyleStore/home

## Main Routes

| Route | Description |
|---|---|
| `/home` | Home page |
| `/products` | Product listing, search and filters |
| `/product-details?productId={id}` | Product details |
| `/register` | User registration |
| `/login` | User login |
| `/logout` | User logout |
| `/profile` | User profile |
| `/cart` | Shopping cart |
| `/checkout` | Checkout |
| `/place-order` | Place an order (POST) |
| `/order-confirmation?orderId={id}` | Order confirmation |
| `/my-orders` | Order history |
| `/order-details?orderId={id}` | Order details |

## Current Limitations

- Only Cash on Delivery is supported.
- Password reset page is available, but backend processing is not implemented yet.

## Future Improvements

- Online payments (UPI and cards)
- Functional password reset
- Admin panel for products and orders

## Project Status

The core e-commerce features have been implemented. The project is being prepared for further testing and improvements.

## Author

Developed as a Java Full Stack Development project.