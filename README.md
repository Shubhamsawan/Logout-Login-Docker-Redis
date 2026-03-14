# Logout-Login-Docker-Redis
Built a Spring Boot project integrated with Redis running in Docker for token management. Implemented Spring Security with JSON Web Token (JWT) authentication including login, logout, add user, and get user APIs. On logout, the JWT token is stored in Redis blacklist to prevent reuse until expiry.
JWT tokens are stateless, meaning the server does not track sessions.

Example scenario:

JWT token expiry = 5 minutes

User logs out after 3 minutes

Token is still valid for 2 minutes

If a hacker steals the token during that time, they can still call APIs.

Solution: Token Blacklisting with Redis

To solve this problem:

When the user logs out, the JWT token is stored in Redis.

The token is stored with its remaining expiry time.

Every API request checks Redis.

If the token exists in Redis (blacklisted), the request is rejected.

This ensures immediate logout and prevents token misuse.

System Architecture
Client
   |
   |  Login Request
   v
Spring Boot Application
   |
   |  Generate JWT Token
   v
Client stores JWT

API Request Flow

Client -> Request with JWT
        |
        v
JWT Authentication Filter
        |
        v
Check Redis Blacklist
        |
   ---------------------
   |                   |
Token Found       Token Not Found
(Blacklisted)        |
   |                 v
Reject Request   Allow API Access
Technologies Used

Spring Boot

Spring Security

JSON Web Token (JWT)

Redis

Docker

Java

Maven

Project Setup Steps
1 Start Redis using Docker

Pull Redis image

docker pull redis

Run Redis container

docker run -d -p 6379:6379 redis

Check running container

docker ps
2 Configure Redis in Spring Boot

Add dependency in pom.xml

<dependency>
 <groupId>org.springframework.boot</groupId>
 <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>
3 Configure Redis Connection

application.properties

spring.redis.host=localhost
spring.redis.port=6379
4 Implement JWT Authentication

Generate JWT token during login.

Example flow:

User Login
   |
   v
AuthenticationManager
   |
   v
Generate JWT Token
   |
   v
Return Token to Client
5 Implement Logout with Token Blacklisting

When user logs out:

Extract JWT token from request header.

Calculate remaining expiration time.

Store token in Redis.

Example logic:

Logout Request
      |
      v
Extract JWT
      |
      v
Store Token in Redis
      |
      v
Token becomes invalid immediately
6 Validate Token for Every API Request

Every API request passes through a JWT filter.

Steps:

Extract token from request header

Check if token exists in Redis

If token exists → Reject request

If token not found → Allow API
