### Backend

This project is a Spring Boot application designed to manage users and files. It includes RESTful APIs for user authentication, file upload, and file management. The backend is organized into the following main components:

#### Project Structure
- **Controllers**: Handle requests and responses.
  - `AuthController`: Manages user authentication (signup and login).
  - `UserController`: Handles user-related operations.
  - `FileController`: Manages file upload and retrieval.
- **Services**: Contain the business logic.
  - `FileStorageService`: Handles file storage operations.
- **Repositories**: Provide database access using Spring Data JPA.
  - `UserRepository`: Manages `User` entities.
  - `FileRepository`: Manages `File` entities.
- **Models**: Represent the database entities.
  - `User`: Represents a user with a list of associated files.
  - `File`: Represents a file with a reference to its owner (`User`).
- **Configuration**: Contains security and utility configurations.
  - `SecurityConfig`: Configures Spring Security for basic authentication.
  - `EncoderConfig`: Provides a password encoder for secure password storage.

#### How to Run the Project

1. **Prerequisites**:
   - Docker


2. **Running with Docker**:
   - Build and start the containers:
     ```bash
     docker-compose up --build
     ```
   - The backend will be available at [http://localhost:8080](http://_vscodecontentref_/1).


4. **API Endpoints**:
   - **Authentication**:
     - `POST /api/auth/signup`: Register a new user.
     - `POST /api/auth/login`: Login with username and password.
   - **Users**:
     - `GET /api/users`: Retrieve all users.
     - `POST /api/users`: Create a new user.
   - **Files**:
     - `POST /api/files/upload/{username}`: Upload a file for a user.
     - `GET /api/files/{username}/files`: Retrieve files for a user.
     - `DELETE /api/files/{username}/files/{fileId}`: Delete a file.