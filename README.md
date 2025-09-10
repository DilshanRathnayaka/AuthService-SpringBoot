# Spring Boot JWT Authentication Service

This project is a **Spring Boot Authentication and Authorization service** built with **JWT (JSON Web Token)**, **Spring Security 6**, and **Hibernate/JPA**.  
It provides user registration, authentication, and role-based access control with privileges.

---

## ✨ Features

- User registration with `ROLE_USER` by default
- User authentication with JWT token generation
- Role and Privilege-based authorization (`@PreAuthorize`)
- Secure password storage using `BCrypt` (strength = 12)
- Custom `UserDetailsService` implementation
- JWT filter for request validation
- Stateless authentication (no sessions)

---

