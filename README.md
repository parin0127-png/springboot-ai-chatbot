# Spring Boot AI Chatbot

A secured AI Chatbot REST API built with Spring Boot, 
JWT Authentication, MySQL and Groq AI.

## Tech Stack
- Java + Spring Boot
- Spring Security + JWT
- MySQL + JPA/Hibernate  
- Groq AI API (llama-3.3-70b)
- BCrypt Password Hashing

## Features
- User registration and login
- JWT protected endpoints
- 5 role-based AI personalities
- Per-user chat history in MySQL
- Reset chat functionality

## API Endpoints
| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /auth/register | Public |
| POST | /auth/login | Public |
| POST | /chat/send | Protected |
| POST | /chat/reset | Protected |
