# Social Media Platform API

A RESTful backend API built with Spring Boot for a professional social media platform similar to LinkedIn.
Authors can register and publish posts. A post can only be created by an existing author.

---

## Tech Stack

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA
- Spring Validation
- PostgreSQL
- Lombok

---

## Project Structure

```
src/main/java/com/example/socialmedia/
├── model/
│   ├── Author.java
│   └── Post.java
├── DTOs/
│   ├── CreateAuthorRequest.java
│   ├── AuthorResponse.java
│   ├── UpdateAuthorRequest.java
│   ├── CreatePostRequest.java
│   ├── PostResponse.java
│   └── UpdatePostRequest.java
├── repository/
│   ├── AuthorRepository.java
│   └── PostRepository.java
├── service/
│   ├── AuthorService.java
│   └── PostService.java
└── controller/
    ├── AuthorController.java
    ├── PostController.java
    └── GlobalExceptionHandler.java
```

---

## Database Configuration

Create a PostgreSQL database named `socialmedia`, then update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/socialmedia
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## How to Run

```bash
./mvnw spring-boot:run
```

The app runs on `http://localhost:8080`

---

## API Endpoints

### Authors

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/authors` | Create a new author |
| GET | `/api/authors` | Get all authors |
| GET | `/api/authors/{id}` | Get author by ID |
| GET | `/api/authors/username/{username}` | Get author by username |
| GET | `/api/authors/email/{email}` | Get author by email |
| GET | `/api/authors/period?start=...&end=...` | Get authors created in a period |
| PUT | `/api/authors/{id}` | Update author profile |
| DELETE | `/api/authors/{id}` | Delete author |

### Posts

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/posts` | Create a new post |
| GET | `/api/posts` | Get all posts |
| GET | `/api/posts/{id}` | Get post by ID |
| GET | `/api/posts/author/{authorId}` | Get all posts by an author |
| GET | `/api/posts/period?start=...&end=...` | Get posts created in a period |
| PUT | `/api/posts/{id}` | Update post title and content |
| DELETE | `/api/posts/{id}` | Delete post by ID |
| DELETE | `/api/posts/author/{authorId}` | Delete all posts by an author |

---

## Request & Response Examples

### Create Author
**POST** `/api/authors`
```json
{
  "fullName": "John Doe",
  "username": "johndoe",
  "email": "john@example.com"
}
```
**Response**
```json
{
  "message": "Author created successfully",
  "fullName": "John Doe",
  "username": "johndoe",
  "email": "john@example.com",
  "createdAt": "2026-06-22T20:00:00"
}
```

### Update Author
**PUT** `/api/authors/1`
```json
{
  "fullName": "John Updated",
  "username": "johnupdated",
  "email": "johnupdated@example.com",
  "bio": "Software engineer with 5 years of experience"
}
```

### Create Post
**POST** `/api/posts`
```json
{
  "title": "My First Post Title Here",
  "content": "This is the content of my first post. It needs to be at least fifty characters long to pass validation.",
  "authorId": 1,
  "visibility": "PUBLIC"
}
```
**Response**
```json
{
  "message": "Post created successfully",
  "title": "My First Post Title Here",
  "content": "This is the content of my first post...",
  "visibility": "PUBLIC",
  "createdAt": "2026-06-22T20:05:00",
  "createdBy": "John Doe"
}
```

### Get by Period
**GET** `/api/authors/period?start=2024-01-01T00:00:00&end=2026-12-31T23:59:59`

---

## Validation Rules

### Author
| Field | Rule |
|-------|------|
| fullName | Minimum 5 characters |
| username | Cannot be blank, must be unique |
| email | Must be a valid email format, must be unique |
| bio | Optional, no character limit |

### Post
| Field | Rule |
|-------|------|
| title | Between 10 and 100 characters |
| content | Between 50 and 2000 characters |
| visibility | Must be PUBLIC or PRIVATE, cannot be null |
| authorId | Author must already exist in the system |

---

## Validation Error Response

When validation fails, the API returns `400 Bad Request`:
```json
{
  "fullName": "Full name must contain at least 5 characters",
  "email": "Email must be valid"
}
```

When a resource is not found:
```json
{
  "error": "Author not found with id: 5"
}
```
