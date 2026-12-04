# Pinned dependency versions

## Frontend runtime

| Package | Version |
|---|---|
| @hookform/resolvers | 5.2.2 |
| axios | 1.21.1 |
| lucide-react | 0.468.0 |
| react | 18.3.1 |
| react-dom | 18.3.1 |
| react-hook-form | 7.62.0 |
| react-hot-toast | 2.6.0 |
| react-router-dom | 7.18.6 |
| recharts | 2.15.4 |
| zod | 4.6.7 |

## Frontend development

| Package | Version |
|---|---|
| @testing-library/jest-dom | 6.8.0 |
| @testing-library/react | 16.3.0 |
| @testing-library/user-event | 14.6.1 |
| @vitejs/plugin-react | 6.3.0 |
| autoprefixer | 10.4.21 |
| jsdom | 26.1.0 |
| postcss | 8.5.33 |
| tailwindcss | 3.4.17 |
| vite | 8.3.8 |
| vitest | 5.1.1 |

## Backend and deployment

Java 17; Spring Boot 3.5.16; Gradle wrapper 8.14.3; Spring dependency-management plugin 1.1.7; JJWT 0.12.6. Spring Boot manages compatible Spring/Hibernate/JDBC/Flyway/JUnit/Mockito/Lombok versions. PostgreSQL 17.7; Docker build images: Gradle 8.14.3 JDK 17, Eclipse Temurin 17 JRE, Node 22 LTS and Nginx 1.28.

`package-lock.json` pins frontend transitive dependencies. The npm audit report accompanies this file. Container images should be digest-pinned and scanned on the target host for production release.
