
#  OAuth2 Login System with Spring Boot

##  Project Overview

This project is a **Spring Boot OAuth2 Authentication System** that enables secure login using **Google and GitHub OAuth2 providers**.

Instead of traditional username/password authentication, the system uses **OAuth2 Authorization Code Flow**, where authentication is handled by trusted identity providers.

After successful login, Spring Security automatically creates an authenticated session for the user.

---

##  Features

*  Google OAuth2 Login
*  Spring Security Integration
*  Auto user details fetch from OAuth provider
*  Custom login success redirection
*  Secure endpoint access control
*  Lightweight configuration using `application.properties`

---

##  Tech Stack

* Java 17+
* Spring Boot
* Spring Security
* OAuth2 Client
* Maven

---

##  Project Structure

```
src/main/java/com/security
│
├── config/            # Security configuration
├── controller/        # REST controllers
├── service/           # Business logic
├── model/entity/      # User model 
└── repository/        # Data layer 
```

---

##  OAuth2 Flow

1. User clicks **Login with Google/GitHub**
2. Redirected to provider login page
3. User enters credentials (handled by provider)
4. Provider returns authorization code
5. Spring Security exchanges code for access token
6. User profile information is fetched
7. Application creates authenticated session
8. User is redirected to home/dashboard

---

##  Configuration (`application.properties`)

```properties
# Google OAuth2 Configuration
spring.security.oauth2.client.registration.google.client-id=YOUR_GOOGLE_CLIENT_ID
spring.security.oauth2.client.registration.google.client-secret=YOUR_GOOGLE_CLIENT_SECRET



```

 How to Run the Project
## 1. Clone the repository
git clone https://github.com/KalyaniV22/oauth2-login-system-springboot.git



### 2. Navigate to project folder bash
cd oauth2-login-system-springboot

### 3. Add OAuth credentials

Update `application.properties` with your:

* Google Client ID
* Google Client Secret
* GitHub Client ID
* GitHub Client Secret

### 4. Run the application

```bash
mvn spring-boot:run
```

### 5. Open in browser

```
http://localhost:server_port
```

---

##  Security Highlights

* OAuth2 Authorization Code Flow
* No password stored in application
* Secure token exchange via Spring Security
* Provider-managed authentication
* CSRF protection enabled by default
