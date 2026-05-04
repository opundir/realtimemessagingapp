# Real-Time Messaging Application

Spring Boot project with:
- Java 21
- Spring Boot
- WebSocket (STOMP)
- JWT authentication
- MySQL persistence
- REST APIs for auth and message history
- Simple browser UI for learning and demoing

## Features
- Register and login users
- JWT-secured REST APIs
- Real-time message broadcasting
- Persist chat messages in MySQL
- Load room message history
- Simple static frontend for quick testing

## Tech Stack
Java, Spring Boot, Spring Security, WebSocket, STOMP, JPA/Hibernate, MySQL, JWT, HTML/CSS/JavaScript

## Run locally
1. Create a MySQL database named `realtime_chat`.
2. Update `src/main/resources/application.yml` with your MySQL username and password.
3. Run the app:
   ```bash
   mvn spring-boot:run
   ```
4. Open `http://localhost:8080`

## API Endpoints
### Auth
- `POST /api/auth/register`
- `POST /api/auth/login`

### Messages
- `GET /api/messages/history/{roomId}`
- `POST /api/messages/join`

### WebSocket
- Endpoint: `/ws`
- Send: `/app/chat.send`
- Subscribe: `/topic/public`

## Sample register request
```json
{
  "username": "ojasvi",
  "email": "ojasvi@example.com",
  "password": "Password@123"
}
```

## Notes
- The frontend is intentionally simple so you can understand the backend clearly.
- JWT secret in `application.yml` should be changed before real use.
