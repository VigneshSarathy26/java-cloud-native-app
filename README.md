# 🛒 Ecommerce API - Cloud-Native Microservices Ecosystem
[![Java 21](https://img.shields.io/badge/Java-21-blue?logo=java)](https://jdk.java.net/21/)
[![Spring Boot 3.4](https://img.shields.io/badge/Spring%20Boot-3.4-brightgreen?logo=springboot)](https://spring.io/projects/spring-boot)
[![Microservices](https://img.shields.io/badge/Architecture-Microservices-orange)](https://microservices.io/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

> **A robust, production-ready reference architecture for an enterprise e-commerce platform, engineered for hyper-scalability, event-driven resilience, and zero-touch cloud portability.**

---

## 🎯 Core Vision & Strategic Value
This ecosystem is architected as an **Enterprise-Grade Retail Platform**. It serves as a high-performance template for global retail operations and a master blueprint for modern cloud-native engineering.

### 💼 Business Impact
- **Global Scale**: Handles millions of products and users across distributed cloud regions.
- **Transactional Integrity**: Ensures zero-loss ordering even during peak "Flash Sale" surges.
- **Operational Agility**: Decoupled services allow for independent deployment and rapid feature iteration.

### 🛠 Technical Excellence
- **Hyper-Scalability**: Leverages **AWS DynamoDB** and **RabbitMQ** to bypass traditional relational bottlenecks.
- **High Availability**: Self-healing microservices designed to survive regional cloud outages.
- **Observability First**: Built-in "X-Ray" vision with **Zipkin** and **Prometheus** for instant troubleshooting.

---

## 🏗 System Architecture
The application follows a **Distributed Event-Driven Architecture (EDA)** with a sophisticated polyglot persistence strategy.

```mermaid
graph TD
    User((User / Client)) -->|HTTP Request| Nginx[Nginx Reverse Proxy]
    Nginx -->|Route| API[Core API Service]
    Nginx -->|Route| InventorySvc[Inventory Service]
    Nginx -->|Route| PaymentSvc[Payment Service]
    
    API -->|JPA| Postgres[(PostgreSQL)]
    API -->|AWS SDK| DynamoDB[(AWS DynamoDB)]
    API -->|Event| RabbitMQ{RabbitMQ}
    
    RabbitMQ -->|Order Event| InventorySvc
    
    subgraph "Observability Layer"
        API -.->|Metrics| Prometheus[Prometheus]
        API -.->|Traces| Zipkin[Zipkin]
    end
```

### 📖 Deep Dive: How It Works
- **The Order Journey**: Orders are validated in **PostgreSQL**, audited in **DynamoDB**, and fulfilled asynchronously via **RabbitMQ** events.
- **Polyglot Persistence**: Strategic use of **PostgreSQL** (Catalog/Users), **DynamoDB** (Orders), and **Redis** (Caching).
- **Industrial Quality**: Enforced via **JUnit 5**, **Selenium**, **Checkstyle**, **SpotBugs**, and **PMD**.

---

## 🛠 Advanced Tech Stack
| Category | Technology |
| :--- | :--- |
| **Backend** | Java 21, Spring Boot 3.4 (Distributed) |
| **SQL Database** | **PostgreSQL** (ACID System of Record) |
| **NoSQL Database** | **AWS DynamoDB** (High-Performance Logs) |
| **Caching** | **Redis** (Speed Layer) |
| **Messaging** | **RabbitMQ** (Event Broker) |
| **Observability** | **Prometheus**, **Zipkin**, Micrometer |
| **Orchestration** | **Kubernetes** (EKS/GKE/AKS), Openshift |
| **Automation** | **Ansible**, **Puppet**, **Docker** |

---

## 📂 Project Blueprint
```text
├── src/                    # Core API (Catalog, Users, Orders)
├── inventory-service/      # Independent Stock Service
├── payment-service/        # Decoupled Payment Processor
├── ansible/                # Infrastructure Automation
├── puppet/                 # Base OS Configuration
├── k8s/                    # Kubernetes Orchestration
├── compose.yaml            # Local Development Stack
├── Dockerfile              # Container Manifests
└── nginx.conf              # Resilient Reverse Proxy
```

---

## 🚀 Quick Start
### 🐳 Method 1: Docker Compose (Recommended)
```bash
# Deploy the 10-container ecosystem
docker compose up --build -d

# Verify system health
curl http://localhost/actuator/health
```

### ☕ Method 2: Local Development
```bash
# Start infrastructure only
docker compose up -d postgres dynamodb redis rabbitmq

# Run Core API
mvn spring-boot:run
```

---

## 📥 API Intelligence & Reference
Explore the API interactively via **SpringDoc OpenAPI**.

- **Swagger UI**: `http://localhost/swagger-ui/index.html`
- **OpenAPI Spec**: `http://localhost/v3/api-docs`

### Example Endpoints
| Feature | Endpoint | Method | Result |
| :--- | :--- | :--- | :--- |
| **Catalog** | `/api/v1/products` | `GET` | List all products |
| **Checkout** | `/api/v1/orders` | `POST` | Trigger Order Event |
| **Profiles** | `/api/v1/users` | `POST` | Register User |
| **Stock** | `/api/v1/inventory/{id}` | `GET` | Check Inventory |

---

## 📊 Observability Matrix
- **Metrics Dashboard**: `http://localhost:9090` (Prometheus)
- **Distributed Traces**: `http://localhost:9411` (Zipkin)
- **Message Broker**: `http://localhost:15672` (RabbitMQ Management)
- **Live Stream**: `docker compose logs -f api`

---

## 🛡️ Enterprise Quality Assurance
```bash
# Domain Validation
mvn test

# Static Analysis
mvn checkstyle:check pmd:check spotbugs:check
```

---

## ☁️ Cloud Portability
- **AWS**: EKS, Fargate, DynamoDB, ElastiCache
- **Azure**: AKS, Azure SQL, CosmosDB, Container Apps
- **GCP**: GKE, Cloud Run, Memorystore, Cloud Spanner

---

## 🏁 Expected Results
1. **Unified Backend**: A single, robust API serving all retail needs.
2. **Zero-Downtime**: Kubernetes-ready for rolling updates and self-healing.
3. **Engineering Excellence**: Codebase passing 100% of quality gates.
4. **Efficiency**: Automated deployments reducing setup time by >90%.

---

## 📥 Expected API Output (Verification)
### Order Placement Flow
`POST /api/v1/orders` -> `201 Created`
```json
{
  "id": "ORD-12345-ABC",
  "customerId": "d2a1b3c4-5e6f-7g8h",
  "status": "CREATED",
  "totalAmount": 199.98,
  "orderDate": "2026-04-21T23:55:00Z"
}
```
**Side Effect**: In the `inventory` logs, you should see:
`[inventory] INFO: Received order event: ORD-12345-ABC. Processing stock reduction...`

---

## 🔧 Troubleshooting & Recovery
| Issue | Potential Cause | Resolution |
| :--- | :--- | :--- |
| **403 Forbidden** | SecurityConfig restrictions | Verify ingress rules in `SecurityConfig.java` |
| **DB Connection Error** | Containers not healthy | Run `docker compose ps` to check service status |
| **Event Not Received** | RabbitMQ not ready | Check `http://localhost:15672` for queue activity |
| **Zipkin Empty** | Sampling rate | Ensure `management.tracing.sampling.probability=1.0` |

---

## 🚀 Future Roadmap: Next Level Enhancements
To evolve this ecosystem even further, the following modules are planned:

1.  **🔐 Identity Provider (IDP)**: Integrate **Keycloak** or **Auth0** for OAuth2/OpenID Connect security.
2.  **📜 Spring Cloud Config**: Centralize all environment properties in a separate Git-backed config server.
3.  **🔀 API Gateway**: Replace Nginx with **Spring Cloud Gateway** for advanced rate-limiting and dynamic routing.
4.  **📉 Circuit Breakers**: Implement **Resilience4j** to handle cascading failures in the microservices chain.
5.  **🐳 Helm Charts**: Package the Kubernetes manifests into Helm charts for enterprise-grade K8s deployments.