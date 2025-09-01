# WebChat API Authentication Guide

## 1. Register a new user

**POST** `/api/auth/register`

**Body (JSON):**
```json
{
  "username": "testuser",
  "email": "test@example.com",
  "password": "password123"
}
```

**Response:**
```json
{
  "message": "User registered successfully",
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0dXNlciIsImV4cCI6MTYxNjIzOTAyMiwiaWF0IjoxNjE2MjA0MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c",
  "user": {
    "id": 1,
    "username": "testuser",
    "email": "test@example.com",
    "createdAt": "2023-03-20T10:30:22",
    "online": false
  }
}
```

## 2. Login with existing user

**POST** `/api/auth/login`

**Body (JSON):**
```json
{
  "username": "testuser",
  "password": "password123"
}
```

**Response:**
```json
{
  "message": "Login successful",
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0dXNlciIsImV4cCI6MTYxNjIzOTAyMiwiaWF0IjoxNjE2MjA0MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c",
  "user": {
    "id": 1,
    "username": "testuser",
    "email": "test@example.com",
    "createdAt": "2023-03-20T10:30:22",
    "online": false
  }
}
```

## 3. Using the token for authenticated requests

After successful login/registration, include the token in the Authorization header for all subsequent requests:

**Header:**
```
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0dXNlciIsImV4cCI6MTYxNjIzOTAyMiwiaWF0IjoxNjE2MjA0MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c
```

## 4. Example authenticated request

**GET** `/api/users`

**Header:**
```
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0dXNlciIsImV4cCI6MTYxNjIzOTAyMiwiaWF0IjoxNjE2MjA0MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c
```