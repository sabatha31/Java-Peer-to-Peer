# Secure File Sharing System

A Java-based client-server file sharing application that enables authenticated users to browse and download files from a central server. The project demonstrates networking fundamentals through TCP socket programming, multithreading, concurrent client handling, and file streaming using Java.

---

## 📌 Overview

This project was developed to explore the fundamentals of distributed systems and network programming in Java. Users must first authenticate with the server before gaining access to the available files. Once authenticated, clients can retrieve a list of shared files and download them over a TCP connection.

The server is capable of handling multiple client connections concurrently by assigning each client its own handler thread.

---

## ✨ Features

* User authentication
* Multi-client support
* Concurrent request handling using threads
* Browse available files
* Download files from the server
* File streaming using byte buffers
* Persistent user and file records
* JavaFX graphical user interface

---

## 🛠 Technologies

* Java
* JavaFX
* TCP Sockets
* Multithreading
* File I/O
* Object-Oriented Programming

---

## 🏗 System Architecture

```text
                +----------------------+
                |      Server          |
                |----------------------|
                | Authentication       |
                | File Repository      |
                | Client Handlers      |
                +----------+-----------+
                           |
          -----------------|-----------------
          |                |               |
      Client 1         Client 2        Client 3
       JavaFX           JavaFX          JavaFX
```

Each client maintains a single socket connection with the server throughout the session. Once authenticated, the same connection is reused for all subsequent requests.

---

## 📂 Project Structure

```text
src
│
├── client
│   ├── Login.java
│   ├── ConnectionHandler.java
│   ├── MusicClientPane.java
│
├── server
│   ├── Server.java
│   ├── MusicHandler.java
│
└── data
    ├── server
    │   ├── Users.txt
    │   ├── Docs.txt
    │   └── Shared Files
    │
    └── client
```

---

## 🔄 Communication Flow

### 1. Client Authentication

The client sends:

```text
AUTHENTHICATE username password
```

The server validates the credentials stored in **Users.txt** and responds with:

```text
true
```

or

```text
false
```

---

### 2. File Listing

Authenticated users request the available files.

Client:

```text
LIST
```

Server:

```text
1 song.mp3
2 report.pdf
3 image.png
...
```

---

### 3. File Download

The client requests a specific file.

```text
DOWNLOAD 2
```

The server:

* Locates the requested file
* Sends the file size
* Streams the file using buffered byte transfer

The client reconstructs the file inside the local download directory.

---

## 🔑 Networking Concepts Demonstrated

* TCP socket programming
* Client-server architecture
* Request-response protocol
* Thread-per-client model
* Buffered byte streams
* Text protocol commands
* File streaming
* Concurrent client handling

---

## 📚 What I Learned

Through this project I gained practical experience with:

* Designing a simple network protocol
* Managing socket communication
* Building concurrent server applications
* Synchronizing client-server interactions
* JavaFX user interface development
* File transmission over TCP
* Object-oriented software design

---

## 🚀 Future Improvements

* Password hashing
* User registration
* File upload support
* Drag-and-drop interface
* Download progress bar
* File integrity verification (SHA-256)
* SSL/TLS encrypted communication
* User permissions
* Search functionality
* Logging system

---

## 👨‍💻 Author

**Mayibongwe Sabatha**

Final-year Computer Science & Mathematical Statistics student passionate about Software Engineering, networking, distributed systems, and backend development.

This project was developed to strengthen my understanding of Java networking, concurrent programming, and software architecture.
