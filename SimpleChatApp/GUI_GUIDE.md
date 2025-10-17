# 🎨 GUI Chat Client - User Guide

## 🌟 Overview
Ang **ChatClientGUI** ay isang modern, interactive graphical interface para sa chat application na may dark theme at user-friendly design!

## ✨ Features ng GUI Version

### 🎨 Visual Design
- **Dark Theme** - Comfortable sa mata, perfect para sa long conversations
- **Color-coded Messages** - Different colors para sa different types of messages:
  - 🟢 Green - User joined notifications
  - 🟠 Orange - User left notifications  
  - 🔵 Light Blue - Your own messages
  - ⚪ White - Messages from other users
- **Timestamps** - Automatic timestamp sa bawat message (HH:mm:ss format)
- **Modern Layout** - Clean, organized interface

### 🎯 Components

#### 1. **Top Panel**
- 💬 Chat Room title
- 👤 Your username display
- 🟢 Connection status indicator
  - 🟢 Green = Connected
  - 🔴 Red = Disconnected

#### 2. **Center Panel**
- Large text area para sa messages
- Auto-scroll sa latest message
- Timestamps para sa bawat message
- Color-coded text

#### 3. **Bottom Panel**
- Text field para sa pag-type ng message
- 📤 Send button (clickable or press Enter)
- Modern styling with borders

## 🚀 How to Use

### Step 1: Start the Server
```bash
# Run server first
java ChatServer
```

### Step 2: Launch GUI Client
```bash
# Run GUI client
java ChatClientGUI
```

O double-click ang `start-client-gui.bat`

### Step 3: Enter Username
- Lalabas ang dialog box asking for username
- Type your preferred username
- Click OK

### Step 4: Start Chatting!
- Type your message sa text field sa baba
- Click "Send 📤" button or press Enter
- Your message will appear sa chat area with timestamp
- Messages from other users will automatically appear

### Step 5: Exit
- Type "exit" or "/exit" tapos send
- Or simply close the window

## 🎨 Color Scheme

```
Primary Color (Green):    #25D366
Secondary Color (Gray):   #2F3640
Background (Dark):        #121212
Text Area Background:     #1E1E1E
Text Color (Light):       #F0F0F0
Your Messages (Blue):     #64B5F6
```

## 💡 Tips

1. **Multiple Windows** - Pwede kang mag-open ng multiple GUI clients para mag-test
2. **Real-time Updates** - Messages appear instantly, walang delay
3. **Timestamps** - Makikita mo kung anong time na-send ang message
4. **Status Indicator** - Always check ang connection status sa top-right
5. **Enter Key** - Press Enter para mag-send, no need to click button

## 🔥 Advantages vs Console Version

| Feature | Console | GUI |
|---------|---------|-----|
| Visual Appeal | ❌ Plain text | ✅ Modern UI |
| Timestamps | ❌ No | ✅ Yes |
| Color Coding | ⚠️ Limited | ✅ Full |
| Easy to Use | ⚠️ Technical | ✅ User-friendly |
| Status Display | ❌ Text only | ✅ Visual indicator |
| Send Button | ❌ Enter only | ✅ Button + Enter |
| Theme | ⚪ Default | 🌙 Dark theme |

## 🎮 Try It Now!

### Quick Test with 2 Users:

1. **Terminal 1**: Start server
   ```bash
   java ChatServer
   ```

2. **Terminal 2**: Start first GUI client
   ```bash
   java ChatClientGUI
   ```
   - Enter username: "Alice"

3. **Terminal 3**: Start second GUI client
   ```bash
   java ChatClientGUI
   ```
   - Enter username: "Bob"

4. **Test**: 
   - Alice types "Hello Bob!"
   - Bob should see the message instantly with timestamp
   - Bob replies "Hi Alice!"
   - Both can see all messages in real-time

## 🎨 GUI Elements Explained

### Message Format:
```
[14:30:25] 📢 Alice joined the chat!
[14:30:30] Alice: Hello everyone!
[14:30:35] Bob: Hi Alice!
[14:30:40] 📢 Charlie joined the chat!
```

### Button States:
- **Normal**: Green (#25D366)
- **Hover**: Darker Green
- **Cursor**: Hand pointer (clickable)

### Connection States:
- **🔴 Disconnected** - Not connected to server
- **🟡 Connecting** - Attempting to connect
- **🟢 Connected** - Successfully connected

## 🛠️ Technical Details

### Java Swing Components Used:
- `JFrame` - Main window
- `JPanel` - Layout containers
- `JTextArea` - Chat display
- `JTextField` - Message input
- `JButton` - Send button
- `JLabel` - Status and title displays
- `JScrollPane` - Scrollable chat area

### Threading:
- **Main Thread**: GUI and user input
- **Listener Thread**: Receiving messages from server
- **Event Dispatch Thread**: Updating GUI components

### Networking:
- Same TCP socket connection as console version
- Compatible with existing ChatServer
- BufferedReader for input
- PrintWriter for output

## 🎓 Para sa mga Developer

Want to customize? Easy lang!

### Change Colors:
```java
// Sa ChatClientGUI.java
private final Color PRIMARY_COLOR = new Color(37, 211, 102);  // Change this
private final Color BACKGROUND_COLOR = new Color(18, 18, 18); // Or this
```

### Change Font:
```java
chatArea.setFont(new Font("Consolas", Font.PLAIN, 14)); // Edit font name/size
```

### Change Window Size:
```java
setSize(700, 600); // Width, Height
```

### Change Server Address:
```java
private static final String SERVER_ADDRESS = "localhost"; // Change to IP
private static final int SERVER_PORT = 1234;             // Change port
```

## 🎉 Enjoy Your Modern Chat Experience!

Mas interactive, mas maganda, at mas user-friendly ang GUI version! Perfect para sa mga users na hindi comfortable sa console interface. 💬✨

---

**Questions?** Check the README.md for more details!
