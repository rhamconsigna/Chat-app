# 💬 Simple Chat Application in Java

## 📋 Overview
A **real-time chat application** built with Java using Sockets and Threads. Multiple clients can connect to a single server and exchange messages instantly. Available in both **Console** and **GUI** versions!

## 🎯 Features
- ✅ Multiple clients can connect simultaneously
- ✅ Real-time message broadcasting
- ✅ User join/leave notifications
- ✅ Thread-based client handling
- ✅ TCP socket communication
- ✅ Clean disconnect handling
- ✅ Username support
- ✅ **Modern GUI with dark theme** 🎨
- ✅ **Timestamps for messages** ⏰
- ✅ **Color-coded messages** 🌈

## 📁 Project Structure
```
SimpleChatApp/
├── start-server.bat         # Quick launch server
├── start-client.bat         # Quick launch console client
├── start-client-gui.bat     # Quick launch GUI client ⭐
└── src/
    ├── ChatServer.java      # Server that manages all connections
    ├── ClientHandler.java   # Handles individual client connections
    ├── ChatClient.java      # Console client application
    └── ChatClientGUI.java   # GUI client application ⭐ NEW!
```

## 🚀 How to Run

### Option A: Using GUI Version (Recommended) ⭐

#### Step 1: Start the Server
Double-click `start-server.bat` or run:
```bash
cd SimpleChatApp/src
java ChatServer
```

#### Step 2: Start GUI Clients
Double-click `start-client-gui.bat` multiple times (one for each user) or run:
```bash
cd SimpleChatApp/src
java ChatClientGUI
```

A modern GUI window will appear with:
- 💬 Chat display area with timestamps
- ✍️ Message input field
- 📤 Send button
- 🟢 Connection status indicator

### Option B: Using Console Version

#### Step 1: Compile the Project
Navigate to the `src` folder and compile all Java files:
```bash
cd SimpleChatApp/src
javac ChatServer.java ClientHandler.java ChatClient.java
```

### Step 2: Start the Server
In a terminal window, run:
```bash
java ChatServer
```
You should see:
```
💬 Chat Server Starting...
✅ Server running on port 1234
⏳ Waiting for clients to connect...
```

### Step 3: Connect Clients
Open **new terminal windows** (one for each client) and run:
```bash
cd SimpleChatApp/src
java ChatClient
```

Each client will:
1. Connect to the server
2. Prompt for a username
3. Show when other users join/leave
4. Display all chat messages in real-time

### Step 4: Start Chatting!
- Type messages and press Enter to send
- Messages appear instantly for all connected users
- Type `exit` to disconnect from the chat

## 🧪 Testing Example

**Terminal 1 - Server:**
```
💬 Chat Server Starting...
✅ Server running on port 1234
⏳ Waiting for clients to connect...

🔗 New client connected: /127.0.0.1
👤 Anna joined the chat
🔗 New client connected: /127.0.0.1
👤 Ben joined the chat
💬 Anna: Hello everyone!
💬 Ben: Hi Anna!
```

**Terminal 2 - Client (Anna):**
```
🔗 Connecting to chat server...
✅ Connected to the server!

Enter your username:
Anna
💬 You can start chatting now. Type 'exit' to quit.

📢 Anna joined the chat!
📢 Ben joined the chat!
Hello everyone!
Anna: Hello everyone!
Ben: Hi Anna!
```

**Terminal 3 - Client (Ben):**
```
🔗 Connecting to chat server...
✅ Connected to the server!

Enter your username:
Ben
💬 You can start chatting now. Type 'exit' to quit.

📢 Ben joined the chat!
Anna: Hello everyone!
Hi Anna!
Ben: Hi Anna!
```

## 🔧 Technical Details

### Server (ChatServer.java)
- Listens on port **1234**
- Accepts multiple client connections
- Maintains a synchronized set of all active clients
- Broadcasts messages to all connected clients
- Handles client disconnections gracefully

### Client Handler (ClientHandler.java)
- Runs in a separate thread for each client
- Manages input/output streams
- Receives messages from the client
- Broadcasts to other clients via the server
- Cleans up resources on disconnect

### Client (ChatClient.java)
- Connects to server on localhost:1234
- Uses two threads:
  - Main thread: reads user input and sends to server
  - Listener thread: receives and displays messages
- Handles exit command and connection cleanup

## 🛡️ Error Handling
- Network failure detection
- Graceful disconnect handling
- Empty message filtering
- Null pointer protection
- Resource cleanup in finally blocks

## 📝 Notes
- Default port is **1234** (can be changed in the code)
- Server must be started **before** clients
- Use `localhost` for local testing
- For network testing, change SERVER_ADDRESS to the server's IP
- Type `exit` to disconnect cleanly

## 🎓 Learning Concepts Demonstrated
1. **Socket Programming** - TCP client-server communication
2. **Multithreading** - Concurrent handling of multiple clients
3. **I/O Streams** - BufferedReader and PrintWriter
4. **Synchronization** - Thread-safe collections
5. **Exception Handling** - Robust error management
6. **Resource Management** - Proper cleanup of resources

## 🚀 Future Enhancements
- [ ] Add timestamps to messages
- [ ] Implement private messaging
- [ ] Add server commands (/list, /help)
- [ ] Save chat history to file
- [ ] Create GUI with JavaFX
- [ ] Add user authentication
- [ ] Implement chat rooms

---

**Enjoy chatting! 💬✨**
