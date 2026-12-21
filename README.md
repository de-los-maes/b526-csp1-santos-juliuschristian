# Recording Studio Console Application

A 3-tier Java console application backed by MySQL for managing Artists, Albums, Songs, Users, and Playlists with role-based access control (`ADMIN` and `USER`).

## Features
- **Authentication & RBAC:** Login, account registration, logout back to auth menu without terminating the app, and separate `ADMIN` / `USER` dashboards.
- **CRUD & Search:** Full Create, Read, Update, and Delete workflows plus keyword search across catalog and playlists.
- **Soft-Delete / Archive & Restore:** Archive and restore playlists (`is_archived`) alongside permanent delete when needed.
- **Playlist Song Management:** Associate and remove songs in playlists via the `playlist_songs` junction table.
- **Input & Exception Handling:** Safe numeric parsing, blank-term validation, and SQL/runtime error handling.

## Use Cases & Sample Usage
- **ADMIN:** Manage Songs, Artists, Albums, and Users; return to auth menu on logout.
- **USER:** Browse catalog, search songs, manage active/archived playlists, and add/remove songs in a playlist.

## Tech Stack & Architecture
- **Language:** Java (Maven / `pom.xml`)
- **Database:** MySQL (JDBC)
- **Architecture:** 3-Tier / Layered (`model` -> `repository` -> `service` -> `cliview`, wired in `App.java`, with `config.DbConnection`).

## Project Structure
```text
b526-csp1-santos-juliuschristian/
├── studio_db.sql
├── README.md
├── pom.xml
└── src/main/java/com/joysistvi/recordingapp/
    ├── App.java
    ├── config/
    ├── model/
    ├── repository/
    ├── service/
    └── cliview/

Database Design
* Schema script location: studio_db.sql (root folder).

* Core tables: users, artists, albums, songs, playlists (includes is_archived), and playlist_songs (playlist_id, song_id).

Getting Started & Running the App
* Create the MySQL database and studio_db.sql

* Update database credentials in DbConnection if needed.

* Press Alt + F12 to run Intellij Terminal.

* Run: mvn compile

Design Decisions
* Kept business validation and blank-name/keyword guards in the service layer.

* Used a junction table (playlist_songs) for many-to-many playlist-song associations.

* Separated ADMIN and USER flows so regular users cannot access admin management menus.

Author
Julius Christian N. Santos