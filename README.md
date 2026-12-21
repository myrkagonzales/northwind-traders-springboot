
<div align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:12304A,50:167D8D,100:A9D6E5&height=180&section=header&text=Northwind%20Traders&fontSize=42&fontColor=ffffff&animation=fadeIn&fontAlignY=38" width="100%" />
  <h3>Spring Boot REST API</h3>
  <p>A backend application built with Java and Spring Boot.</p>
</div>

---

## About the Project

Northwind Traders is a backend development project built using **Java and Spring Boot**. The project focuses on developing RESTful APIs and organizing application logic using a layered architecture.

Through this project, I practiced building endpoints, handling HTTP requests, and working with product data through controllers, services, and repositories.

## Features

- 📦 Retrieve a list of products.
- 🔍 Retrieve an individual product by ID.
- ➕ Create new products.
- ✏️ Update existing products.
- 🗑️ Delete products.
- 🔌 Expose functionality through REST API endpoints.
- 🧪 Test API requests and responses using Insomnia.

## Technologies & Tools

<p align="left">
  <img src="https://img.shields.io/badge/Java-12304A?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring_Boot-167D8D?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/Maven-A9D6E5?style=for-the-badge&logo=apachemaven&logoColor=12304A" alt="Maven" />
  <img src="https://img.shields.io/badge/Insomnia-12304A?style=for-the-badge&logo=insomnia&logoColor=white" alt="Insomnia" />
  <img src="https://img.shields.io/badge/GitHub-334E68?style=for-the-badge&logo=github&logoColor=white" alt="GitHub" />
  <img src="https://img.shields.io/badge/IntelliJ_IDEA-A9D6E5?style=for-the-badge&logo=intellij-idea&logoColor=12304A" alt="IntelliJ IDEA" />
</p>

## API Endpoints

The application exposes the following product endpoints:

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Retrieve all products |
| GET | `/api/products/{id}` | Retrieve a product by ID |
| POST | `/api/products` | Create a new product |
| PUT | `/api/products/{id}` | Update an existing product |
| DELETE | `/api/products/{id}` | Delete a product |

## Example Request

**POST** `/api/products`

Example JSON body:

```json
{
  "name": "Chai Tea",
  "category": "Beverages",
  "price": 18.00
}
```

## What I Learned

Working on this project helped me strengthen my understanding of:

- Building REST APIs with Spring Boot.
- Understanding HTTP methods and API communication.
- Organizing code using controllers, services, and repositories.
- Handling product data through CRUD operations.
- Testing endpoints and responses with Insomnia.
- Using Maven to manage and build a Java application.
- Applying Git and GitHub for version control.

---

<div align="center">
  <p>🌱 Continuously learning, building, and growing as a developer.</p>
</div>
