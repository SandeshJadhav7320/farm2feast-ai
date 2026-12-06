# 🌾 Farm2Feast – AI-Powered E-Commerce Platform

Farm2Feast is a full-stack e-commerce platform designed to connect customers with quality food products through a seamless online shopping experience.

The platform includes a customer-facing shopping application, an administrative dashboard, order management, product management, and an AI-powered assistant that helps administrators manage products and orders using natural language.

The project follows a microservice-oriented architecture with independent frontend, Store backend, and AI backend applications.

---

## 📌 Table of Contents

1. [Project Overview](#-project-overview)
2. [Key Features](#-key-features)
3. [Technology Stack](#-technology-stack)
4. [System Architecture](#-system-architecture)
5. [AI Assistant Workflow](#-ai-assistant-workflow)
6. [Project Structure](#-project-structure)
7. [Prerequisites](#-prerequisites)
8. [Installation and Setup](#-installation-and-setup)
9. [Environment Configuration](#-environment-configuration)
10. [Running the Application](#-running-the-application)
11. [API Overview](#-api-overview)
12. [Authentication and Security](#-authentication-and-security)
13. [Deployment](#-deployment)
14. [Troubleshooting](#-troubleshooting)
15. [Future Enhancements](#-future-enhancements)

---

## 🚀 Project Overview

Farm2Feast provides an integrated e-commerce solution with three major components:

### 1. Frontend Application
A responsive React application that allows customers to browse products, manage their shopping experience, place orders, and interact with the platform.

Administrators can access a dashboard to manage products, monitor orders, and use the AI assistant.

### 2. Store Backend
A Spring Boot REST API responsible for the core e-commerce functionality, including:

- Product management
- Customer management
- Order processing
- Order status management
- Payment status management
- Revenue reporting
- Database operations
- Authentication and authorization

### 3. AI Backend
A separate Spring Boot application integrated with Spring AI.

It provides an AI-powered administrative assistant that understands natural-language instructions and interacts with the Store backend through REST APIs and Spring AI tools.

---

## ✨ Key Features

### Customer Features

- Browse available products.
- View product details.
- Manage shopping cart.
- Place orders.
- View order information.
- Track order status.
- Access customer-related functionality.

### Admin Features

- Manage products.
- Add new products using AI chat.
- Update existing products using AI chat.
- View all customer orders.
- View individual order details.
- View order count.
- View revenue summary.
- View revenue trends.
- Change order status.
- Change payment status.

### AI Assistant Features

The AI assistant provides a unified chat interface for administrative operations.

Administrators can interact with the system using natural-language messages instead of manually navigating different management screens.

Example instructions:

**Product Management**
- Add a new product named Organic Makhana.
- Update the price of product 12.
- Change the quantity of product 15.

**Order Management**
- Show me all customer orders.
- Show order 105 details.
- How many orders have been placed?
- Show the revenue summary.
- Change order 105 status to processing.
- Mark order 105 as delivered.

**Payment Management**
- Mark order 105 as paid.
- Change payment status of order 105 to refunded.
- Set order 105 payment status to pending.
- Mark order 105 payment as failed.

---

## 🛠 Technology Stack

### Frontend

- React
- TypeScript
- Vite
- Tailwind CSS
- Axios / Fetch API
- Lucide React

### Store Backend

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- Hibernate
- REST APIs
- Relational Database

### AI Backend

- Java
- Spring Boot
- Spring AI
- ChatClient
- AI Tool Calling
- RestClient
- REST API Communication

### Development and Deployment

- Git and GitHub
- Maven
- npm
- Render (backend hosting, where configured)
- Environment variables

---

## 🏗 System Architecture

The application uses three independent components.

```text
                  CUSTOMER / ADMIN
                         |
                         |
                         v
                REACT FRONTEND
                 (TypeScript)
                         |
             +-----------+-----------+
             |                       |
             v                       v
       STORE BACKEND             AI BACKEND
       (Spring Boot)            (Spring AI)
             |                       |
             |                       |
             v                       v
          DATABASE          AI MODEL / PROVIDER
                                     |
                                     |
                                     v
                              ADMIN AI TOOLS
                                     |
                                     |
                                     v
                              ORDER API CLIENT
                                     |
                                     |
                                     v
                              STORE BACKEND
```

### Communication Flow

1. The user interacts with the React frontend.
2. The frontend sends HTTP requests to the appropriate backend.
3. The Store backend handles normal e-commerce operations.
4. Administrative AI messages are sent to the AI backend.
5. The AI backend uses Spring AI to understand the administrator's request.
6. Spring AI selects the appropriate tool.
7. The selected tool calls the Store backend using REST APIs.
8. The Store backend validates and performs the requested operation.
9. The AI backend returns the result to the frontend.
10. The frontend displays the response in the chat interface.

---

## 🤖 AI Assistant Workflow

The AI assistant uses a unified chat architecture.

Instead of creating separate chat windows for adding products, updating products, and managing orders, all administrative operations are handled through one chat interface.

### Product Addition Workflow

```text
Admin Message
     |
     v
AI Assistant
     |
     v
Identify ADD_PRODUCT Intent
     |
     v
Collect Product Information
     |
     v
Create Product Draft
     |
     v
Ask for Missing Information
     |
     v
Admin Confirmation + Image
     |
     v
Store Backend API
     |
     v
Product Created
```

### Product Update Workflow

```text
Admin Message
     |
     v
AI Assistant
     |
     v
Identify UPDATE_PRODUCT Intent
     |
     v
Identify Product ID
     |
     v
Retrieve Existing Product
     |
     v
Collect Requested Changes
     |
     v
Show Updated Draft
     |
     v
Admin Confirmation
     |
     v
Store Backend API
     |
     v
Product Updated
```

### Order Management Workflow

```text
Admin Message
     |
     v
AI Assistant
     |
     v
Identify ORDER Intent
     |
     v
Select Appropriate Order Tool
     |
     +-----------------------------+
     |             |               |
     v             v               v
 Get Orders    Get Order       Get Revenue
               By ID           Information
     |
     v
Store Backend API
     |
     v
Return Order Information
     |
     v
Display Result in Chat
```

### Order Status Update Workflow

```text
Admin: Change order 105 to processing
                  |
                  v
           Spring AI Assistant
                  |
                  v
           changeOrderStatus()
                  |
                  v
             OrderApiClient
                  |
                  v
      PATCH /api/admin/orders/105/status
                  |
                  v
          Store Order Controller
                  |
                  v
             Order Service
                  |
                  v
              Database
                  |
                  v
          Updated Order Response
                  |
                  v
             AI Chat UI
```

### Payment Status Update Workflow

```text
Admin: Mark order 105 as paid
                  |
                  v
           Spring AI Assistant
                  |
                  v
          changePaymentStatus()
                  |
                  v
             OrderApiClient
                  |
                  v
 PATCH /api/admin/orders/105/payment-status
                  |
                  v
       Store AdminOrderController
                  |
                  v
             OrderService
                  |
                  v
              Database
                  |
                  v
          Updated Order Response
                  |
                  v
             AI Chat UI
```

**Important:** Updating an order's payment status is not the same as processing an actual refund through a payment gateway. Actual refunds must be handled and verified through the payment provider.

---

## 📂 Project Structure

The repository structure may vary depending on how the applications are organized.

### Frontend

```text
frontend/
│
├── src/
│   ├── components/
│   │   ├── AdminAIChatWindow.tsx
│   │   └── ProductCard.tsx
│   │
│   ├── hooks/
│   │   └── useAdminAIChat.ts
│   │
│   ├── services/
│   │   └── adminAIService.ts
│   │
│   ├── types/
│   │   └── adminAI.ts
│   │
│   ├── App.tsx
│   └── main.tsx
│
├── public/
├── package.json
├── vite.config.ts
└── README.md
```

### Store Backend

```text
store-backend/
│
└── src/main/java/
    └── com/example/backend/
        ├── product/
        ├── order/
        │   ├── controller/
        │   ├── dto/
        │   ├── entity/
        │   ├── repository/
        │   └── service/
        │
        ├── user/
        ├── security/
        └── config/
```

### AI Backend

```text
ai-backend/
│
└── src/main/java/
    └── com/example/fashion_ai/
        ├── admin/
        │   ├── controller/
        │   ├── service/
        │   └── dto/
        │
        ├── assistant/
        │   ├── controller/
        │   ├── service/
        │   └── dto/
        │
        ├── order/
        │   ├── client/
        │   └── tool/
        │
        └── config/
```

---

## 💻 Prerequisites

Install the following software before running the project.

| Software | Purpose |
|---|---|
| Node.js and npm | Frontend development |
| Java JDK | Backend development |
| Maven | Backend dependency management |
| Git | Version control |
| MySQL or configured database | Data storage |
| IDE (IntelliJ IDEA / VS Code) | Development |

Recommended versions:

- Node.js 20 or later
- Java 17 or the version configured in the Maven projects
- Maven 3.8 or later

Also ensure you have access to an AI model provider and a valid API key for the AI backend.

---

## ⚙️ Installation and Setup

Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate into the project directory:

```bash
cd Farm2Feast
```

### 1. Frontend Setup

Navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Create a `.env` file in the frontend root directory.

Configure the backend URLs:

```env
VITE_API_BASE_URL=http://localhost:8080
VITE_AI_API_BASE_URL=http://localhost:8081
```

Use the actual environment variable names expected by your frontend source code. If your project uses different names, configure those names instead.

Start the frontend:

```bash
npm run dev
```

The Vite development server will display the local URL, usually:

```text
http://localhost:5173
```

### 2. Store Backend Setup

Open the Store backend directory:

```bash
cd store-backend
```

Configure the database connection in `application.properties` or `application.yml`.

Example:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
```

Configure the required environment variables before starting the application.

Build the application:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

The Store backend will run on its configured port, for example:

```text
http://localhost:8080
```

### 3. AI Backend Setup

Open the AI backend directory:

```bash
cd ai-backend
```

Configure the AI model provider and Store backend URL.

Example configuration:

```properties
server.port=8081

store.api.base-url=${STORE_API_BASE_URL}

spring.ai.openai.api-key=${OPENAI_API_KEY}
```

The AI provider configuration must match the Spring AI model dependency used in the project.

Configure the environment variables:

```env
STORE_API_BASE_URL=http://localhost:8080
OPENAI_API_KEY=your_ai_provider_api_key
```

Build the application:

```bash
mvn clean install
```

Start the AI backend:

```bash
mvn spring-boot:run
```

The AI backend will run on:

```text
http://localhost:8081
```

---

## 🔐 Environment Configuration

Do not commit passwords, API keys, database credentials, or JWT secrets to GitHub.

Use environment variables or a local environment configuration file that is excluded from Git.

Example `.gitignore` entries:

```gitignore
.env
.env.*
!.env.example

application-local.properties
application-local.yml

target/
node_modules/
dist/

*.log
.idea/
.vscode/
```

Create example configuration files with placeholder values if other developers need to know which environment variables are required.

Never publish real credentials in `.env.example`.

---

## ▶️ Running the Application

Start all three applications.

| Application | Local URL |
|---|---|
| React Frontend | http://localhost:5173 |
| Store Backend | http://localhost:8080 |
| AI Backend | http://localhost:8081 |

Recommended startup order:

1. Start the database.
2. Start the Store backend.
3. Start the AI backend.
4. Start the React frontend.

Once all applications are running, open the frontend in your browser.

Log in using an account with the appropriate administrator permissions to access the admin dashboard and AI assistant.

---

## 🔗 API Overview

The Store backend exposes REST endpoints for product, customer, and order operations.

### Order APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/admin/orders` | Retrieve all orders |
| GET | `/api/admin/orders/{orderId}` | Retrieve a specific order |
| GET | `/api/admin/orders/count` | Retrieve order count |
| PATCH | `/api/admin/orders/{orderId}/status` | Update order status |
| PATCH | `/api/admin/orders/{orderId}/payment-status` | Update payment status |
| PATCH | `/api/admin/orders/{orderId}/ship` | Ship an order |
| GET | `/api/admin/orders/revenue-summary` | Retrieve revenue summary |
| GET | `/api/admin/orders/revenue-trend?days=7` | Retrieve revenue trends |

### AI Assistant APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/admin-ai/assistant/chat` | Send a message to the AI assistant |
| POST | `/api/admin-ai/assistant/{conversationId}/confirm` | Confirm a product operation |
| DELETE | `/api/admin-ai/assistant/{conversationId}` | Cancel a product operation |

Administrative endpoints must be protected by the configured authentication and authorization mechanism.

---

## 🔒 Authentication and Security

The application uses JWT-based authentication for secured backend operations.

The frontend obtains an authentication token and sends it with requests to protected APIs.

The AI backend forwards the administrator's JWT token when communicating with secured Store backend endpoints.

Security considerations:

- Restrict administrative APIs to authorized administrators.
- Validate incoming request data.
- Validate order and payment status transitions.
- Protect AI provider API keys.
- Never expose JWT tokens in application logs.
- Never commit production credentials to GitHub.
- Apply CORS rules appropriate to the deployment environment.

---

## ☁️ Deployment

The project can be deployed as three separate applications.

### Frontend Deployment

Deploy the React application to a frontend hosting provider.

Configure the production environment variables to point to the deployed Store and AI backend URLs.

### Store Backend Deployment

Deploy the Spring Boot Store backend to a Java-compatible hosting provider.

Configure:

- Database connection
- JWT configuration
- CORS allowed origins
- Production profile
- Required environment variables

### AI Backend Deployment

Deploy the AI backend separately.

Configure:

- AI provider API key
- Store backend base URL
- Server port
- Authentication requirements
- Production environment variables

Example production configuration:

```env
VITE_API_BASE_URL=YOUR_STORE_BACKEND_URL
VITE_AI_API_BASE_URL=YOUR_AI_BACKEND_URL
```

```env
STORE_API_BASE_URL=YOUR_STORE_BACKEND_URL
OPENAI_API_KEY=YOUR_AI_PROVIDER_API_KEY
```

Update the values with the actual deployed URLs and credentials.

---

## 🐛 Troubleshooting

### 1. Frontend cannot connect to backend

Check:

- Backend application is running.
- API base URLs are correct.
- CORS configuration allows the frontend origin.
- Required environment variables are configured.

### 2. HTTP 401 Unauthorized

Possible causes:

- Missing JWT token.
- Expired JWT token.
- Invalid authentication header.

Verify that requests include:

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

### 3. HTTP 403 Forbidden

The authenticated user may not have administrator permissions.

Verify the Spring Security role configuration and ensure the account has the required admin authority.

### 4. HTTP 500 Internal Server Error

Check:

- Backend application logs.
- Database connectivity.
- AI provider configuration.
- REST API request and response.
- Spring AI tool execution errors.

### 5. AI assistant cannot retrieve orders

Verify:

- The Store backend is reachable from the AI backend.
- The Store API URL is correct.
- The JWT token is forwarded correctly.
- The administrator has access to the order endpoints.

### 6. AI assistant cannot update payment status

Verify:

- The `/payment-status` endpoint is available.
- The request body contains `paymentStatus`.
- The requested value is supported by the Store backend.
- The AI tool is calling the correct API endpoint.
- The Store backend returns the updated order.

---

## 🚀 Future Enhancements

Potential future improvements include:

- AI-powered product recommendations.
- Advanced order analytics.
- AI-assisted inventory management.
- Automated customer support.
- Payment gateway refund integration.
- Order status change confirmation workflow.
- Shipping and tracking management through AI.
- Improved AI conversation memory.
- Automated notifications for important order events.

---

## 👨‍💻 Development Notes

Farm2Feast is developed as a modular application to separate customer-facing functionality, core business operations, and AI-powered administrative features.

The separation of the Store backend and AI backend makes it possible to develop, deploy, and maintain AI functionality independently from the main e-commerce system.

---

## 📄 License

This project is developed for educational and development purposes.

Add an appropriate open-source license if you intend to distribute or reuse the project publicly.

---

**Farm2Feast – Bringing smart technology to food commerce.** 🌾
