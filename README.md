# 🚀 HydraServer - Multithreaded TCP Server in Java

> A multithreaded TCP server built using Java Socket Programming to handle multiple client connections concurrently while exploring networking, concurrency, and backend system fundamentals.

![Java](https://img.shields.io/badge/Java-17+-orange)
![Socket Programming](https://img.shields.io/badge/Socket-Programming-blue)
![Multithreading](https://img.shields.io/badge/Multithreading-Java-green)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

---

# 📖 Overview

HydraServer is a multithreaded TCP server developed in Java to understand how real backend servers communicate with clients over a network.

The project demonstrates the fundamentals of:

- TCP/IP Communication
- Java Socket Programming
- Multithreading
- Client-Server Architecture
- Java I/O Streams
- Concurrent Request Handling

Unlike a single-threaded server that processes one client at a time, HydraServer creates a dedicated thread for every incoming client connection, allowing multiple clients to communicate with the server simultaneously.

---

# ✨ Features

- ✅ Multithreaded Client Handling
- ✅ TCP Socket Communication
- ✅ Concurrent Client Connections
- ✅ Java Thread-based Architecture
- ✅ Client-Server Communication
- ✅ Lightweight and Easy to Understand
- ✅ Educational Backend Project

---

# 🏗️ Project Architecture

```
                    Client 1
                        │
                    Client 2
                        │
                    Client 3
                        │
                        ▼

                +----------------+
                |  ServerSocket  |
                +----------------+
                        │
                 accept()
                        │
      ----------------------------------
      │               │               │
      ▼               ▼               ▼
  Thread 1        Thread 2        Thread 3
      │               │               │
 Handle Client    Handle Client   Handle Client
```

The **main thread** continuously listens for incoming client connections.

Whenever a client connects:

1. A new Socket is created.
2. A dedicated worker thread is spawned.
3. That thread handles communication with the connected client.
4. Meanwhile, the main thread immediately returns to listening for new clients.

---

# 🧠 How It Works

### Step 1

The server opens a TCP port using:

```java
ServerSocket serverSocket = new ServerSocket(8010);
```

---

### Step 2

The server waits for incoming connections.

```java
Socket clientSocket = serverSocket.accept();
```

---

### Step 3

A new thread is created for the connected client.

```java
Thread thread = new Thread(...);
thread.start();
```

---

### Step 4

The worker thread communicates with the client using

- Socket
- PrintWriter
- BufferedReader

---

### Step 5

The main server continues accepting new clients without blocking.

---

# 📂 Project Structure

```
HydraServer/
│
├── Server.java
├── Client.java
└── README.md
```

---

# ⚙️ Technologies Used

- Java
- Java Networking (Socket API)
- TCP/IP
- Multithreading
- Java I/O
- OOP

---

# 🚀 Getting Started

## Clone Repository

```bash
git clone https://github.com/itsamitshekhawat17/HydraProxy.git
```

---

## Navigate

```bash
cd HydraProxy
```

---

## Compile

```bash
javac Server.java
javac Client.java
```

---

## Run Server

```bash
java Server
```

---

## Run Client

```bash
java Client
```

Multiple client instances can be executed simultaneously to observe concurrent request handling.

---

# 📚 Concepts Demonstrated

### Networking

- TCP Protocol
- Client-Server Architecture
- ServerSocket
- Socket
- Port Communication

### Java

- Classes & Objects
- Exception Handling
- Lambda Expressions
- Functional Interfaces
- Try-With-Resources

### Concurrency

- Threads
- Runnable
- Thread Lifecycle
- Concurrent Client Handling

### Java I/O

- BufferedReader
- PrintWriter
- InputStream
- OutputStream

---

# 🧩 Why Multithreading?

## Single Threaded Server

```
Client A → Processing

Client B → Waiting

Client C → Waiting
```

Only one client can be processed at a time.

---

## Multithreaded Server

```
Client A → Thread A

Client B → Thread B

Client C → Thread C
```

Every client is handled independently, significantly improving responsiveness and scalability.

---

# 💡 What I Learned

Through this project, I gained practical understanding of:

- Java Socket Programming
- TCP Communication
- Concurrent Programming
- Thread Lifecycle
- Client-Server Architecture
- Java I/O Streams
- Resource Management
- Network Programming Fundamentals

---

# 🔮 Future Improvements

- [ ] Thread Pool using ExecutorService
- [ ] Graceful Server Shutdown
- [ ] Logging Framework
- [ ] Request Parsing
- [ ] HTTP Protocol Support
- [ ] Configuration File
- [ ] Client Authentication
- [ ] Unit Testing
- [ ] Docker Support

---

# 🤝 Contributing

Contributions, suggestions, and improvements are welcome.

Feel free to fork the repository and submit a pull request.

---

# 👨‍💻 Author

**Amit Singh**

- GitHub: https://github.com/itsamitshekhawat17
- LinkedIn: https://linkedin.com/in/itsamitsingh17

---

⭐ If you found this project useful, consider giving it a star!
