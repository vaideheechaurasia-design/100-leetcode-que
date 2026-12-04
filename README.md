# StaffSync — Modern Human Resource Management System

> **Tagline:** *People First. Work Smarter.*  
> **Academic & Professional Track:** ServiceNow University / SkillWallet Capstone Project  
> **Technology Stack:** MERN (MongoDB, Express.js, React.js, Node.js), Bootstrap 5, Custom CSS

---

## 📌 Project Overview

**StaffSync** is an enterprise-grade Human Resource Management System (HRMS) engineered to modernize and streamline human resource workflows for modern organizations. Built on the MERN stack with a responsive Bootstrap 5 interface, StaffSync unifies employee records, automated attendance tracking, hierarchical leave approvals, training programs, company broadcasts, and role-tailored dashboards into a secure, single-tenant web application.

---

## 👥 Supported User Roles

StaffSync enforces strict Role-Based Access Control (RBAC) across three primary user roles:

1. **HR / Administrator:** Enterprise-wide governance, employee onboarding and deactivation, department structure, global leave policies, company-wide announcements, training programs, and comprehensive audit logs.
2. **Manager:** Departmental oversight, attendance tracking for direct reports, leave request reviews (approvals and rejections), and team training monitoring.
3. **Employee:** Self-service personal profile management, daily attendance check-in and check-out, leave applications and balance tracking, training course enrollment, and company announcements feed.

---

## 🛠️ Technology Stack

| Layer | Technology | Key Details |
| :--- | :--- | :--- |
| **Frontend SPA** | React.js (v18+) | React Router v6, Context API, responsive layout |
| **Styling & UI** | Bootstrap 5 & Custom CSS | Responsive enterprise design, WCAG 2.1 AA accessible |
| **API Client** | Axios | Configured with automatic JWT refresh interceptors |
| **Backend Framework** | Express.js (v4+) & Node.js | Modular monolith architecture, RESTful JSON API |
| **Database & ODM** | MongoDB Atlas & Mongoose | Document modeling, compound indexes, soft deletes |
| **Authentication** | JWT & bcryptjs | 15-minute access token, 7-day httpOnly refresh cookie |
| **Security Suite** | Helmet, CORS, Rate Limiters | NoSQL injection prevention, XSS mitigation, CSRF protection |
| **Testing** | Jest, Supertest, RTL | Unit, integration, and component testing suites |

---

## 🏛️ System Architecture

StaffSync adopts a **Modular Monolith** architecture with a clean separation of concerns across nine layers:

```mermaid
graph LR
    Client["React 18 SPA (Bootstrap 5)"]
    API["Axios API Client (Interceptors)"]
    Server["Express.js Application Server"]
    Auth["JWT & RBAC Middleware"]
    Logic["Controllers & Business Services"]
    Models["Mongoose Models Layer"]
    DB[("MongoDB Atlas Cloud Database")]

    Client --> API
    API -->|"REST API / HTTPS"| Server
    Server --> Auth
    Auth --> Logic
    Logic --> Models
    Models --> DB
```

For the comprehensive architectural specification, diagrams, permission matrices, and REST API catalogs, please refer to:
📖 **[Full Architecture & Requirements Document](docs/SYSTEM_ARCHITECTURE_AND_REQUIREMENTS.md)**

---

## 📑 Phased Development Roadmap

StaffSync is developed using an incremental, phased methodology:

- [x] **Phase 1: Requirements Analysis and System Architecture Design** *(Completed)*
  - Workspace assessment
  - Functional & non-functional requirements (FR-001 to FR-060, NFR-001 to NFR-030)
  - Granular RBAC permissions matrix
  - Modular monolith system architecture and request-response sequence diagrams
  - MongoDB database schemas (11 collections) and ERD
  - Complete REST API specification (14 modules, 55+ endpoints)
  - Production security, JWT lifecycle, and privacy architecture
- [ ] **Phase 2: Project Setup and Backend Foundation**
- [ ] **Phase 3: Core Database Models and Business Logic**
- [ ] **Phase 4: Backend REST API Implementation & Route Testing**
- [ ] **Phase 5: Frontend React Setup & Core Component Library**
- [ ] **Phase 6: Frontend Feature Integration & Role-Based Dashboards**
- [ ] **Phase 7: End-to-End Integration, Security Auditing & Polish**
- [ ] **Phase 8: Production Deployment & GitHub Portfolio Documentation**

---

## 🔒 Security Standards

StaffSync adheres to modern enterprise application security principles:
* **Password Hashing:** `bcryptjs` with 12 salt rounds and constant-time comparisons.
* **Dual-Token JWT:** Short-lived access tokens (15m) paired with rotating refresh tokens stored in secure, `httpOnly`, `SameSite=Strict` cookies.
* **Backend Authorization:** Server-side RBAC and data-ownership verification on every protected route.
* **Defensive Middleware:** `helmet` headers, strict CORS whitelisting, multi-tier rate limiting, and NoSQL operator stripping via `express-mongo-sanitize`.
* **Data Privacy:** Sensitive fields (salaries, SSN, password hashes) excluded from standard responses via Mongoose projection filters.

---

## 📄 License & Attribution

Designed and developed for **ServiceNow University / SkillWallet**.  
All rights reserved © StaffSync Engineering Team.
