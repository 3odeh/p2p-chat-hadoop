# 🌐 Peer-to-Peer Chat System using Hadoop (Java & JavaFX)

This project implements a **Peer-to-Peer (P2P) Chat System** using **Java**, **JavaFX**, and **Apache Hadoop (HDFS)**.  
It demonstrates how Hadoop’s distributed storage can be used for peer coordination, eliminating the need for a central server while allowing clients to register, discover, and communicate directly.

---

## 📖 Table of Contents
- [Overview](#overview)
- [System Architecture](#system-architecture)
- [System Flows](#system-flows)
- [Design Details](#design-details)
- [Screenshots](#screenshots)
- [How to Run](#how-to-run)
- [Technologies Used](#technologies-used)
- [License](#license)

---

## 🧩 Overview

This system allows clients to communicate **directly via TCP sockets** while using **Hadoop Distributed File System (HDFS)** as a **shared directory** for user registration and discovery.  
Each client stores its information in a personal file on HDFS (`<username>.txt`), which includes:

- Username  
- IP Address  
- Port Number  
- Timestamp  

Other clients can read these files to find online peers and connect directly — creating a **fully decentralized** chat network.

---

## ⚙️ System Architecture

### Components

- **Client Application (JavaFX UI)**  
  - Registers a new user in HDFS.  
  - Sends periodic heartbeat updates.  
  - Reads HDFS files to list active clients.  
  - Initiates peer-to-peer chat via TCP sockets.

- **Hadoop Distributed File System (HDFS)**  
  - Stores all client information files.  
  - Managed by **NameNode** and **DataNodes**.  
  - Provides redundancy, reliability, and fault tolerance.  

### Architecture Diagram

![System Architecture Diagram](https://github.com/user-attachments/assets/92ea7eac-aee0-4d2c-8cca-dee4e8e4ea0a)

> Clients interact with HDFS to store/retrieve user info and use direct socket connections for chat.

---

## 🔄 System Flows

### 1. **Client Registration**
- Client creates `<username>.txt` in HDFS with user info.
- If already exists and inactive, overwrites it.
- Otherwise, shows an error if username is already active.

### 2. **Heartbeat**
- Every second, the client updates its file with new timestamp and port.
- Reads all other client files in `/user_data` to identify active peers.

### 3. **Request Chat**
- Client A reads Client B’s file (e.g., `Mohammad.txt`) from HDFS.
- Retrieves B’s IP and port and establishes a TCP connection.

### 4. **Peer-to-Peer Communication**
- Clients send messages directly via sockets.
- Each chat session handled by separate threads for asynchronous operation.

---

## 🧠 Design Details

### Client-Side Features
- Register on startup and create a file in HDFS.
- Update (alive) file periodically with current time.
- Parse HDFS files to identify other active users.
- Connect via socket and maintain chat sessions in a HashMap.
- Multithreaded architecture for smooth UI and chat.

### Hadoop Integration
- Acts as distributed coordination storage.
- Each client’s data stored as a text file in `/user_data`.
- Concurrent reads are supported, and HDFS handles replication automatically.

---

## 🖼️ Screenshots

### Login Screen
![Client Registration](https://github.com/user-attachments/assets/97987201-cdc6-42d9-88dc-8405763d4b64)

### Active Clients
![Heartbeat Screen](https://github.com/user-attachments/assets/fe637127-4fdf-4ad7-9ee8-f3fe6772d76b)

### Request Chat
![Chat Request](https://github.com/user-attachments/assets/1bc004da-8848-450b-8f8c-9a79c3e5672e)

### Chat Window
![Client Chat Communication](https://github.com/user-attachments/assets/4d04a0b5-7b12-449f-8769-8112425957c8)

---

## 🚀 How to Run

### 🖥️ Requirements
- Java JDK 23+  
- JavaFX SDK  
- Apache Hadoop (Configured locally)  
- IDE: IntelliJ / Eclipse / VS Code  

### ⚙️ Steps
1. **Start Hadoop Services**
   ```bash
   start-dfs.cmd
   start-yarn.cmd
   ```

2. **Create Directory in HDFS**
   ```bash
   hdfs dfs -mkdir /user_data
   ```

3. **Run Client Applications**
   - Open multiple instances of `ClientAppHadoop.java`
   - Enter unique usernames
   - Begin chatting with active users

4. **Verify Files**
   - Access the Hadoop Web UI at  
     [http://localhost:9870/explorer.html](http://localhost:9870/explorer.html)

---

## 🛠️ Technologies Used
- **Java** (Sockets, Threads, I/O)  
- **JavaFX** (UI Layer)  
- **Apache Hadoop (HDFS)**  
- **TCP/IP Networking**  
- **Multithreading**  

---

## 📄 License
This project is licensed under the **MIT License** — free to use and modify for educational purposes.

---

### ⭐ If you found this project helpful, please give it a star on GitHub!
