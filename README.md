# Recording Studio Console Application

A **3-tier Java console application** backed by MySQL for managing Artists, Albums, Songs, Users, and Playlists. It implements role-based access control (RBAC) with two user roles: `ADMIN` and `USER`.

## Features

- **Authentication & Role-Based Access Control (RBAC)**
  - User login and account registration.
  - Separate `ADMIN` and `USER` dashboards.
  - Logout returns users to the authentication menu without terminating the application.
  - Restricted access to administrative functions.

- **Catalog Management (CRUD)**
  - Create, view, update, and delete Artists, Albums, and Songs.
  - Manage registered user accounts.
  - Browse and search the music catalog.

- **Playlist Management**
  - Create, view, update, and delete playlists.
  - Archive and restore playlists using the `is_archived` status.
  - Separate active and archived playlists.
  - Permanently delete playlists when necessary.

- **Playlist Song Management**
  - Add songs to existing playlists.
  - Remove songs from playlists.
  - Uses the `playlist_songs` junction table to manage many-to-many relationships.

- **Input Validation & Exception Handling**
  - Safe numeric input parsing.
  - Blank-input and keyword validation.
  - SQL exception and runtime error handling.

## Use Cases & Sample Workflows

### ADMIN
- Log in using an administrator account.
- Manage Songs, Artists, and Albums.
- View, add, update, and delete user accounts.
- Log out and return to the authentication menu.

### USER
- Register and log in using a regular user account.
- Browse Artists, Albums, and Songs.
- Search for songs using keywords.
- Create and manage playlists.
- View active and archived playlists.
- Archive and restore playlists.
- Add or remove songs from playlists.
- Log out and return to the authentication menu.

## Tech Stack & Architecture

| Component | Technology |
|---|---|
| Programming Language | Java |
| Build Tool | Apache Maven |
| Database | MySQL |
| Database Connectivity | JDBC |
| Database Driver | MySQL Connector/J |
| Password Hashing | jBCrypt |
| Data Serialization | Protocol Buffers (dependency of MySQL Connector/J) |
| IDE | IntelliJ IDEA |

### Application Architecture

The application follows a **3-tier / layered architecture**, separating presentation, business logic, and data access responsibilities.

1. **Presentation Layer (`cliview`)** – Handles console menus, user interaction, and displayed information.
2. **Business Logic Layer (`service`)** – Handles application rules, validation, and business operations.
3. **Data Access Layer (`repository`)** – Handles database operations through JDBC.

Additional components:
- `model` – Contains the application's data models and entities.
- `config` – Contains database connection configuration.
- `App.java` – Application entry point and dependency wiring.

## Project Structure

```text
b526-csp1-santos-juliuschristian/
│
├── studio_db.sql
├── README.md
├── pom.xml
│
└── src/
    └── main/
        └── java/
            └── com/
                └── joysistvi/
                    └── recordingapp/
                        ├── App.java
                        │
                        ├── config/
                        │
                        ├── model/
                        │
                        ├── repository/
                        │
                        ├── service/
                        │
                        └── cliview/
```

## Database Design

The application uses a MySQL database named `studio_db` (assuming this is the database name configured in `DbConnection`).

**Database schema script:** `studio_db.sql`

### Core Database Tables

| Table | Description |
|---|---|
| `users` | Stores user account information, credentials, and assigned roles. |
| `artists` | Stores artist information. |
| `albums` | Stores album information and artist associations. |
| `songs` | Stores song information and album associations. |
| `playlists` | Stores user-created playlists, including their archive status (`is_archived`). |
| `playlist_songs` | Junction table that establishes many-to-many relationships between playlists and songs. |

## Getting Started & Running the Application

### Prerequisites

Make sure the following are installed and configured:

- Java Development Kit (JDK 17 or compatible).
- Apache Maven.
- MySQL Server.
- IntelliJ IDEA or another Java-compatible IDE.

### 1. Clone the Repository

```bash
git clone https://github.com/de-los-maes/b526-csp1-santos-juliuschristian
```

Navigate to the project directory:

```bash
cd b526-csp1-santos-juliuschristian
```

### 2. Set Up the Database

1. Start your MySQL server.
2. Open MySQL Workbench or your preferred MySQL client.
3. Execute the `studio_db.sql` script located in the project root directory.
4. Verify that the database and required tables have been created successfully.

Alternatively, import the SQL script through the terminal:

```bash
mysql -u root -p < studio_db.sql
```

### 3. Configure Database Credentials

Open:

```text
src/main/java/com/joysistvi/recordingapp/config/DbConnection.java
```

Update the database URL, username, and password to match your local MySQL configuration.

**Security Note:** Avoid committing actual database passwords or sensitive credentials to a public repository.

### 4. Compile the Application

Open the IntelliJ IDEA integrated Terminal using:

```text
Alt + F12
```

Navigate to the project directory and execute:

```bash
mvn clean compile
```

### 5. Run the Application

If the project is configured with the Maven Exec Plugin, execute:

```bash
mvn exec:java -Dexec.mainClass="com.joysistvi.recordingapp.App"
```

Alternatively, run `App.java` directly through IntelliJ IDEA.

## Design Decisions

- **Layered Architecture:** Separates presentation, business logic, and database operations to improve maintainability and organization.
- **Repository Pattern:** Centralizes database access and separates SQL operations from business logic.
- **Service-Level Validation:** Keeps business rules, blank-field checks, and keyword validation within the service layer.
- **Role-Based Access Control:** Separates administrative and regular-user workflows to prevent unauthorized access to management features.
- **Many-to-Many Relationship:** Uses the `playlist_songs` junction table to associate multiple songs with multiple playlists.
- **Soft Delete / Archiving:** Uses the `is_archived` field to preserve playlists while allowing users to archive and restore them.
- **Exception Handling:** Implements input validation and error handling to improve application stability.

## Author

**Julius Christian N. Santos**