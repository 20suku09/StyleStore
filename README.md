# StyleStore

StyleStore is a fashion e-commerce web application built with Java Servlets, JSP and MySQL, following an MVC structure with a DAO layer.

## About the Project

StyleStore allows users to browse fashion products, search and filter them, manage their shopping cart, place orders and manage their profiles. It follows the MVC (Model-View-Controller) architecture and uses the DAO pattern to separate database operations from business logic.

## Features

- User registration, login and logout (passwords hashed with PBKDF2)
- View and update user profile
- Featured products and shop-by-category sections on the home page
- Size-based product variants
- Home page and product listing
- Search, filtering (category, brand, price, size), sorting and pagination
- Product details with size selection
- Shopping cart: add, update, remove and clear items
- Checkout with delivery details and Cash on Delivery
- Stock check and stock update when an order is placed
- Order confirmation, order history and order details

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

```
StyleStore/
├── .gitignore
├── README.md
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/stylestore/
    │   │   ├── controller/    # Servlets
    │   │   ├── dao/           # DAO interfaces
    │   │   │   └── impl/      # JDBC implementations
    │   │   ├── model/         # Entity classes
    │   │   └── util/          # Database connection
    │   ├── resources/         # db.properties (not committed)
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

### 1. Clone the repository

```bash
git clone <your-repository-url>
cd StyleStore
```

### 2. Set up the database

Create a database named `fashion_store`:

```sql
CREATE DATABASE fashion_store;
```

The application uses these tables:

`users`, `categories`, `products`, `product_images`, `product_variants`, `cart`, `cart_items`, `orders`, `order_items`

> The SQL schema script is not yet included in this repository. The tables must be created before running the application.

### 3. Configure the database connection

Create `src/main/resources/db.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/fashion_store
db.username=your_username
db.password=your_password
```

Keep your database credentials private. Do not upload `db.properties` to GitHub.

### 4. Build and run

**With Maven:**

```bash
mvn clean package
```

Copy `target/StyleStore.war` into Tomcat's `webapps` folder and start Tomcat.

**With Eclipse:**

1. Import the project as an **Existing Maven Project**.
2. Add it to a Tomcat 10.1+ server.
3. Start the server.

Open <http://localhost:8080/StyleStore/home>

## Main Routes

| Route | Description |
|---|---|
| `/home` | Home page |
| `/products` | Product listing, search and filters |
| `/product-details?productId={id}` | Product details |
| `/register`, `/login`, `/logout` | Authentication |
| `/profile` | User profile |
| `/cart` | Shopping cart |
| `/checkout` | Checkout |
| `/place-order` | Place an order (POST) |
| `/order-confirmation?orderId={id}` | Order confirmation |
| `/my-orders` | Order history |
| `/order-details?orderId={id}` | Order details |

## Current Limitations

- Only Cash on Delivery is supported.
- Password reset has a page but no backend processing yet.

## Future Improvements

- Online payments (UPI and cards)
- Working password reset
- Admin panel for products and orders

## Project Status

The core e-commerce features have been implemented. The project is being prepared for further testing and improvements.

## Author

Developed as a Java Full Stack Development project.
