# 🌐🤖💼 Multi-Tenant SaaS Management System

## 🔍🛡️📁 Overview

This is a **🌐 Multi-Tenant SaaS App** built to manage 🏢 companies, 👤 users, 📂 projects, and ✅ tasks in a 🔒 secure and 📈 scalable way. Each tenant (🏢) has isolated 📊 data while sharing the same 🖥️ application instance, enabling multi-company management without compromising 🔐 privacy.

The project implements **👥 role-based access control** and **🔑 JWT authentication**, ensuring that 👤 users only access resources they are authorized to use.

---

## 🚀✨⚙️ Key Features

- 🌐 **Multi-Tenant Architecture:** 📊 Data isolation per tenant for maximum 🔒 security.
- 🔑 **JWT Authentication:** Secure 🔑 token-based login and session 🕒 management.
- 👥 **Role-Based Access Control:** Roles include `SUPER_ADMIN`, `ADMIN`, and standard 👤 users.
- 🏢 **Tenant, Project & Task Management:** Create and manage 🏢 tenants, 👤 users, 📂 projects, and ✅ tasks efficiently.
- ⚙️ **Extensible & Scalable:** Designed for future 🛠️ feature expansion and additional modules.
- 📊 **Audit & Security Ready:** Basic 🔐 security measures in place to protect sensitive 📊 data.

---

## 🛠️💻🗂️ Tech Stack

- **Backend:** Spring Boot, Spring Security, Spring Data JPA/Hibernate
- **Database:** **🗄️ SQL Server**
- **Authentication:** 🔑 JWT (JSON Web Token)
- **Build Tool:** ⚙️ Maven
- **Java Version:** ☕ 17+

---

## 👑🛡️🔑 Role Permissions

| Role         | Accessible Endpoints                                             |
| ------------ | ---------------------------------------------------------------- |
| SUPER_ADMIN | `/register`, `/addtenant`, `/adduser`, `/addproject`, `/addtask` |
| ADMIN        | `/addtenant`, `/adduser`, `/addproject`, `/addtask`              |
| USER         | Limited 📂 project & ✅ task access (view only)                   |

---

## ✅📂📋 Tasks Management

- Create, update, and assign ✅ tasks to 👤 users within each 🏢 tenant.
- Filter ✅ tasks by status (⏳ pending, ⚙️ in progress, ✅ completed).
- ✅ Tasks are associated with specific 📂 projects and 🏢 tenants to maintain full 📊 data isolation.

---

## 🚀🛠️📥 Getting Started

### 📋 Prerequisites

- ☕ Java 17 or above
- ⚙️ Maven
- 🗄️ SQL Server database
- 🐙 Git

### 💻 Installation

1. Clone the 📂 repository:
```bash
git clone https://github.com/Mahmoud-elmedany/multi-tenant-saas.git
```

2. Navigate to the 📂 project directory:
```bash
cd your-repo-name
```

3. Configure the `application.properties` or `application.yml` file with your **🗄️ SQL Server credentials** and 🔑 JWT secret.

4. Build and run the 🖥️ application:
```bash
mvn clean install
mvn spring-boot:run
```

---

## 🏃‍♂️🔑📲 Usage

- Register a **SUPER_ADMIN** to initialize the 🖥️ system.
- Add 🏢 tenants, 👤 users, 📂 projects, and ✅ tasks via provided endpoints.
- Use 🔑 JWT tokens to authenticate requests and enforce 👥 role-based access.

---

## 📜⚖️📝 License

This project is licensed under the **MIT License**. See the [LICENSE](LICENSE) file for details.

---

## 📬❤️💻 Contact

Created with ❤️ by **Mahmoud mohmaed**  
GitHub: [Mahmoud-elmedany (Mahmoud_elmedany)](https://github.com/Mahmoud-elmedany)

