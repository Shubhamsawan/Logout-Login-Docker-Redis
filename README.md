# Logout-Login-Docker-Redis
Built a Spring Boot project integrated with Redis running in Docker for token management. Implemented Spring Security with JSON Web Token (JWT) authentication including login, logout, add user, and get user APIs. On logout, the JWT token is stored in Redis blacklist to prevent reuse until expiry.
