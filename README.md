# Task 5 – Spring Security 6 and JWT

## Setup

1. Install JDK 17, Maven and MySQL.
2. Set MySQL password in `application.properties`.
3. Set `JWT_SECRET` to a Base64-encoded random secret (at least 32 decoded bytes). Example for PowerShell:
   `$bytes = New-Object byte[] 32; [Security.Cryptography.RandomNumberGenerator]::Fill($bytes); [Convert]::ToBase64String($bytes)`
   Then set it for the current terminal: `$env:JWT_SECRET="PASTE_GENERATED_VALUE"`.
4. Run `mvn spring-boot:run`.

## Test with Postman

- POST `http://localhost:8080/api/auth/register` body `{"username":"username","password":"StrongPass@123"}`. Save returned token.
- POST `/api/auth/login` with same body to obtain a fresh token.
- GET `/api/employees` with Authorization → Bearer Token. A registered ROLE_USER can read.
- POST/PUT/DELETE `/api/employees` require ROLE_ADMIN. For a demo, promote a test user by updating the `role` column in `app_users` to `ROLE_ADMIN` directly in your local database. Never expose public admin registration.

Passwords are stored using BCrypt. JWT is stateless and expires after 24 hours. Keep the JWT secret private.
