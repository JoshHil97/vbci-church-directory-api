# 📖 VBCI Church Directory API (Spring Boot + PostgreSQL)

This is the **backend API** for the VBCI Church Directory project.

It powers the React + TypeScript frontend here:  
👉 https://github.com/JoshHil97/vbci-church-directory-ui  

The goal of this API is to provide a clean, RESTful interface for managing
**church members and ministries**: creating, updating, searching, and deleting
records in a relational PostgreSQL database.

---

## 🧰 Tech Stack

![Java](https://img.shields.io/badge/Java-17-007396?style=flat&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?style=flat&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat&logo=postgresql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=flat&logo=apachemaven&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=flat&logo=docker&logoColor=white)

- **Language:** Java
- **Framework:** Spring Boot
- **Build Tool:** Maven (wrapper included: `mvnw`)
- **Database:** PostgreSQL
- **Packaging:** Dockerfile for containerised deployment

---

## ✨ What This API Does

- Exposes REST endpoints for managing **members** (and optionally ministries).
- Handles **CRUD operations**:
  - Create member
  - Read/list members
  - Update member
  - Delete member
- Supports **searching members** by name, email, or ministry (used by the UI).
- Talks to a **PostgreSQL** database with a proper schema.
- Designed to be consumed by the React + TypeScript frontend.

---

## 🧱 Domain Model (conceptual)

Typical `Member` fields (as used by the UI):

- `id` – unique identifier
- `fullName`
- `email`
- `phone`
- `ministry`
- `createdAt` / `updatedAt` (optional)

If you’ve added more (e.g. address, birthday, notes, active flag), you can extend this
section in future.

---

## 🔌 Example REST Endpoints

> Adjust these if your actual paths differ, but this is the intended shape.

| Method | Path              | Description                       |
|--------|-------------------|-----------------------------------|
| GET    | `/api/members`    | Get all members                  |
| GET    | `/api/members/{id}` | Get a single member by ID       |
| GET    | `/api/members/search?query=children` | Search by name/email/ministry |
| POST   | `/api/members`    | Create a new member              |
| PUT    | `/api/members/{id}` | Update an existing member       |
| DELETE | `/api/members/{id}` | Delete a member                 |

The React frontend calls these endpoints via `VITE_API_URL` configured in its `.env`.

---

## 🚀 Getting Started (Local Development)

### 1️⃣ Prerequisites

- Java 17+
- Maven (or use the included `mvnw` wrapper)
- PostgreSQL running locally or in Docker

### 2️⃣ Clone the repo

```bash
git clone https://github.com/JoshHil97/vbci-church-directory-api.git
cd vbci-church-directory-api
