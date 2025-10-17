import javax.swing.*;
import javax.swing.border.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ChatClientGUI Enhanced - Premium chat client with advanced UI and features
 */
public class ChatClientGUI extends JFrame {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 1234;
    
    // Network components
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    
    // GUI components
    private JTextPane chatPane;
    private StyledDocument doc;
    private JTextField messageField;
    private JButton sendButton;
    private JButton emojiButton;
    private JButton clearButton;
    private JLabel statusLabel;
    private JLabel usernameLabel;
    private JLabel onlineCountLabel;
    private String username;
    private int messageCount = 0;
    
    // Enhanced Color Scheme - Modern Discord-like theme
    private final Color PRIMARY_COLOR = new Color(88, 101, 242);
    private final Color ACCENT_COLOR = new Color(255, 115, 0);
    private final Color SECONDARY_COLOR = new Color(32, 34, 37);
    private final Color BACKGROUND_COLOR = new Color(47, 49, 54);
    private final Color TEXT_AREA_BG = new Color(54, 57, 63);
    private final Color INPUT_BG = new Color(64, 68, 75);
    private final Color TEXT_COLOR = new Color(220, 221, 222);
    private final Color SELF_MESSAGE_COLOR = new Color(114, 137, 218);
    private final Color JOIN_COLOR = new Color(67, 181, 129);
    private final Color LEAVE_COLOR = new Color(250, 166, 26);
    private final Color SYSTEM_COLOR = new Color(153, 170, 181);
    
    // Emoji collection with text alternatives
    private final String[][] EMOJIS = {
        {"😀", ":)"}, {"😂", ":D"}, {"❤️", "<3"}, {"👍", "+1"},
        {"👋", "hi"}, {"🎉", "yay"}, {"🔥", "fire"}, {"✨", "*"},
        {"💯", "100"}, {"🚀", ">>>"}, {"💬", "msg"}, {"👀", "eyes"}
    };
    
    public ChatClientGUI() {
        initializeGUI();
    }
    
    private void initializeGUI() {
        // Frame setup
        setTitle("◆ Chat Room - Enhanced Edition");
        setSize(850, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main panel with gradient effect
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(BACKGROUND_COLOR);
        
        // Top panel - Header
        JPanel topPanel = createTopPanel();
        mainPanel.add(topPanel, BorderLayout.NORTH);
        
        // Center panel - Chat area with sidebar
        JPanel centerPanel = createCenterPanel();
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Bottom panel - Input area with toolbar
        JPanel bottomPanel = createBottomPanel();
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Window closing event
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                disconnect();
            }
        });
        
        setVisible(true);
        
        // Connect to server after GUI is visible
        connectToServer();
    }
    
    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout(10, 0));
        topPanel.setBackground(SECONDARY_COLOR);
        topPanel.setBorder(new CompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 3, 0, PRIMARY_COLOR),
            new EmptyBorder(15, 15, 15, 15)
        ));
        
        // Left side - Title with icon
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftPanel.setBackground(SECONDARY_COLOR);
        
        JLabel titleLabel = new JLabel("◆ CHAT ROOM");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        leftPanel.add(titleLabel);
        
        // Center - Username with badge
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerPanel.setBackground(SECONDARY_COLOR);
        
        usernameLabel = new JLabel("");
        usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        usernameLabel.setForeground(TEXT_COLOR);
        
        centerPanel.add(usernameLabel);
        
        // Right side - Status and online count
        JPanel rightPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        rightPanel.setBackground(SECONDARY_COLOR);
        
        statusLabel = new JLabel("● Disconnected", JLabel.RIGHT);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        statusLabel.setForeground(Color.RED);
        
        onlineCountLabel = new JLabel("♦ Users: 0", JLabel.RIGHT);
        onlineCountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        onlineCountLabel.setForeground(SYSTEM_COLOR);
        
        rightPanel.add(statusLabel);
        rightPanel.add(onlineCountLabel);
        
        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(centerPanel, BorderLayout.CENTER);
        topPanel.add(rightPanel, BorderLayout.EAST);
        
        return topPanel;
    }
    
    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(BACKGROUND_COLOR);
        centerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Chat area with styled text support
        chatPane = new JTextPane();
        chatPane.setEditable(false);
        // Use emoji-supporting font for chat display
        chatPane.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
        chatPane.setBackground(TEXT_AREA_BG);
        chatPane.setForeground(TEXT_COLOR);
        chatPane.setMargin(new Insets(15, 15, 15, 15));
        
        doc = chatPane.getStyledDocument();
        
        // Scroll pane with custom styling
        JScrollPane scrollPane = new JScrollPane(chatPane);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 2),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        
        return centerPanel;
    }
    
    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(BACKGROUND_COLOR);
        bottomPanel.setBorder(new EmptyBorder(0, 10, 10, 10));
        
        // Toolbar panel
        JPanel toolbarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        toolbarPanel.setBackground(BACKGROUND_COLOR);
        
        // Emoji button - text only to avoid rendering issues
        emojiButton = createStyledButton("⚡ Emoji", ACCENT_COLOR);
        emojiButton.addActionListener(e -> showEmojiPicker());
        
        // Clear button - text only to avoid rendering issues
        clearButton = createStyledButton("✖ Clear", new Color(237, 66, 69));
        clearButton.addActionListener(e -> clearChat());
        
        toolbarPanel.add(emojiButton);
        toolbarPanel.add(clearButton);
        
        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout(10, 0));
        inputPanel.setBackground(BACKGROUND_COLOR);
        
        // Message input field with enhanced styling
        messageField = new JTextField();
        // Use emoji-supporting font
        messageField.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 15));
        messageField.setBackground(INPUT_BG);
        messageField.setForeground(TEXT_COLOR);
        messageField.setCaretColor(PRIMARY_COLOR);
        messageField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 2, true),
            new EmptyBorder(12, 15, 12, 15)
        ));
        
        // Placeholder effect
        messageField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                messageField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(ACCENT_COLOR, 2, true),
                    new EmptyBorder(12, 15, 12, 15)
                ));
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                messageField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY_COLOR, 2, true),
                    new EmptyBorder(12, 15, 12, 15)
                ));
            }
        });
        
        // Send button with gradient effect
        sendButton = createStyledButton("► SEND", PRIMARY_COLOR);
        sendButton.setPreferredSize(new Dimension(130, 50));
        sendButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        
        // Action listeners
        sendButton.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());
        
        // Character counter
        JLabel charCountLabel = new JLabel("0 / 500", JLabel.RIGHT);
        charCountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        charCountLabel.setForeground(SYSTEM_COLOR);
        
        messageField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                int length = messageField.getText().length();
                charCountLabel.setText(length + " / 500");
                if (length > 450) {
                    charCountLabel.setForeground(LEAVE_COLOR);
                } else {
                    charCountLabel.setForeground(SYSTEM_COLOR);
                }
            }
        });
        
        // Input container
        JPanel inputContainer = new JPanel(new BorderLayout(5, 5));
        inputContainer.setBackground(BACKGROUND_COLOR);
        inputContainer.add(messageField, BorderLayout.CENTER);
        inputContainer.add(charCountLabel, BorderLayout.SOUTH);
        
        inputPanel.add(inputContainer, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        
        bottomPanel.add(toolbarPanel, BorderLayout.NORTH);
        bottomPanel.add(inputPanel, BorderLayout.CENTER);
        
        return bottomPanel;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(8, 15, 8, 15));
        
        // Hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private void showEmojiPicker() {
        JDialog emojiDialog = new JDialog(this, "Pick an Emoji or Symbol", false);
        emojiDialog.setSize(400, 280);
        emojiDialog.setLocationRelativeTo(this);
        emojiDialog.getContentPane().setBackground(SECONDARY_COLOR);
        
        JPanel emojiPanel = new JPanel(new GridLayout(3, 4, 12, 12));
        emojiPanel.setBackground(SECONDARY_COLOR);
        emojiPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        for (String[] emojiPair : EMOJIS) {
            String emoji = emojiPair[0];
            String textAlt = emojiPair[1];
            
            JButton emojiBtn = new JButton("<html><center><span style='font-size:20px'>" + emoji + "</span><br><small>" + textAlt + "</small></center></html>");
            emojiBtn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
            
            emojiBtn.setBackground(TEXT_AREA_BG);
            emojiBtn.setForeground(TEXT_COLOR);
            emojiBtn.setBorderPainted(false);
            emojiBtn.setFocusPainted(false);
            emojiBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            emojiBtn.setPreferredSize(new Dimension(65, 55));
            
            emojiBtn.addActionListener(e -> {
                messageField.setText(messageField.getText() + " " + emoji + " ");
                emojiDialog.dispose();
                messageField.requestFocus();
            });
            
            emojiBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    emojiBtn.setBackground(PRIMARY_COLOR);
                }
                
                @Override
                public void mouseExited(MouseEvent e) {
                    emojiBtn.setBackground(TEXT_AREA_BG);
                }
            });
            
            emojiPanel.add(emojiBtn);
        }
        
        // Add info label
        JLabel infoLabel = new JLabel("Click to add quick reactions to your message!", JLabel.CENTER);
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        infoLabel.setForeground(SYSTEM_COLOR);
        infoLabel.setBorder(new EmptyBorder(5, 5, 10, 5));
        
        emojiDialog.setLayout(new BorderLayout());
        emojiDialog.add(emojiPanel, BorderLayout.CENTER);
        emojiDialog.add(infoLabel, BorderLayout.SOUTH);
        emojiDialog.setVisible(true);
    }
    
    private void clearChat() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to clear the chat history?",
            "Clear Chat",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (choice == JOptionPane.YES_OPTION) {
            chatPane.setText("");
            messageCount = 0;
            appendSystemMessage("Chat cleared!");
        }
    }
    
    private void connectToServer() {
        // Custom dialog for username
        JDialog dialog = new JDialog(this, "Welcome! 👋", true);
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.getContentPane().setBackground(BACKGROUND_COLOR);
        
        JPanel contentPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        contentPanel.setBackground(BACKGROUND_COLOR);
        contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel label = new JLabel("Enter your username:", JLabel.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(TEXT_COLOR);
        
        JTextField usernameInput = new JTextField();
        usernameInput.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        usernameInput.setBackground(INPUT_BG);
        usernameInput.setForeground(TEXT_COLOR);
        usernameInput.setCaretColor(PRIMARY_COLOR);
        usernameInput.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 2),
            new EmptyBorder(10, 10, 10, 10)
        ));
        
        JButton okButton = createStyledButton("Join Chat! 🚀", PRIMARY_COLOR);
        okButton.setPreferredSize(new Dimension(120, 40));
        
        okButton.addActionListener(e -> {
            username = usernameInput.getText().trim();
            if (!username.isEmpty()) {
                dialog.dispose();
            }
        });
        
        usernameInput.addActionListener(e -> okButton.doClick());
        
        contentPanel.add(label);
        contentPanel.add(usernameInput);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.add(okButton);
        
        dialog.add(contentPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
        
        if (username == null || username.isEmpty()) {
            username = "Anonymous" + (int)(Math.random() * 1000);
        }
        
        usernameLabel.setText("♦ " + username);
        
        try {
            appendSystemMessage("Connecting to server...");
            socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            
            // Update status
            statusLabel.setText("● Connected");
            statusLabel.setForeground(JOIN_COLOR);
            appendSystemMessage("✓ Connected successfully!");
            
            // Send username
            in.readLine(); // Read prompt
            out.println(username);
            
            // Start listener thread
            Thread listenerThread = new Thread(new MessageListener());
            listenerThread.setDaemon(true);
            listenerThread.start();
            
        } catch (IOException e) {
            appendSystemMessage("X Connection failed: " + e.getMessage());
            statusLabel.setText("● Connection Failed");
            JOptionPane.showMessageDialog(
                this,
                "Could not connect to server.\nPlease make sure the server is running on port " + SERVER_PORT,
                "Connection Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void sendMessage() {
        String message = messageField.getText().trim();
        
        if (message.isEmpty()) {
            return;
        }
        
        if (message.length() > 500) {
            JOptionPane.showMessageDialog(
                this,
                "Message too long! Maximum 500 characters.",
                "Message Length Error",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        if (message.equalsIgnoreCase("/exit") || message.equalsIgnoreCase("exit")) {
            disconnect();
            return;
        }
        
        // Special commands
        if (message.startsWith("/")) {
            handleCommand(message);
            return;
        }
        
        // Send to server
        if (out != null) {
            out.println(message);
            messageField.setText("");
            messageCount++;
        }
    }
    
    private void handleCommand(String command) {
        if (command.equalsIgnoreCase("/help")) {
            appendSystemMessage(">> Available Commands:");
            appendSystemMessage("  /help - Show this help message");
            appendSystemMessage("  /clear - Clear chat history");
            appendSystemMessage("  /exit - Disconnect from chat");
            appendSystemMessage("  /stats - Show your stats");
        } else if (command.equalsIgnoreCase("/stats")) {
            appendSystemMessage(">> Your Stats:");
            appendSystemMessage("  Username: " + username);
            appendSystemMessage("  Messages sent: " + messageCount);
            appendSystemMessage("  Connection: " + statusLabel.getText());
        } else if (command.equalsIgnoreCase("/clear")) {
            clearChat();
        } else {
            appendSystemMessage("? Unknown command. Type /help for available commands.");
        }
        messageField.setText("");
    }
    
    private void appendSystemMessage(String message) {
        appendStyledMessage(">> SYSTEM", message, SYSTEM_COLOR, true);
    }
    
    private void appendStyledMessage(String sender, String message, Color color, boolean isBold) {
        SwingUtilities.invokeLater(() -> {
            try {
                String timestamp = new SimpleDateFormat("HH:mm:ss").format(new Date());
                
                // Timestamp style
                SimpleAttributeSet timeStyle = new SimpleAttributeSet();
                StyleConstants.setForeground(timeStyle, SYSTEM_COLOR);
                StyleConstants.setFontSize(timeStyle, 11);
                
                // Sender style
                SimpleAttributeSet senderStyle = new SimpleAttributeSet();
                StyleConstants.setForeground(senderStyle, color);
                StyleConstants.setBold(senderStyle, isBold);
                StyleConstants.setFontSize(senderStyle, 13);
                
                // Message style
                SimpleAttributeSet messageStyle = new SimpleAttributeSet();
                StyleConstants.setForeground(messageStyle, TEXT_COLOR);
                StyleConstants.setFontSize(messageStyle, 13);
                
                doc.insertString(doc.getLength(), "[" + timestamp + "] ", timeStyle);
                doc.insertString(doc.getLength(), sender + ": ", senderStyle);
                doc.insertString(doc.getLength(), message + "\n", messageStyle);
                
                chatPane.setCaretPosition(doc.getLength());
            } catch (BadLocationException e) {
                e.printStackTrace();
            }
        });
    }
    
    private class MessageListener implements Runnable {
        @Override
        public void run() {
            try {
                String message;
                while ((message = in.readLine()) != null) {
                    String finalMessage = message;
                    
                    // Parse and style messages
                    if (finalMessage.contains("joined the chat")) {
                        String user = finalMessage.replace("📢 ", "").replace(" joined the chat!", "");
                        appendStyledMessage(">> SYSTEM", user + " joined the chat!", JOIN_COLOR, true);
                    } else if (finalMessage.contains("left the chat")) {
                        String user = finalMessage.replace("📢 ", "").replace(" left the chat.", "");
                        appendStyledMessage(">> SYSTEM", user + " left the chat.", LEAVE_COLOR, true);
                    } else if (finalMessage.contains(": ")) {
                        String[] parts = finalMessage.split(": ", 2);
                        if (parts.length == 2) {
                            String sender = parts[0];
                            String msg = parts[1];
                            Color msgColor = sender.equals(username) ? SELF_MESSAGE_COLOR : PRIMARY_COLOR;
                            appendStyledMessage(sender, msg, msgColor, false);
                        }
                    } else {
                        appendStyledMessage(">> MESSAGE", finalMessage, TEXT_COLOR, false);
                    }
                }
            } catch (IOException e) {
                appendSystemMessage("⚠ Connection to server lost.");
                statusLabel.setText("● Disconnected");
                statusLabel.setForeground(Color.RED);
            }
        }
    }
    
    private void disconnect() {
        try {
            appendSystemMessage("Disconnecting from server...");
            
            if (out != null) {
                out.println("exit");
            }
            
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
            
            statusLabel.setText("● Disconnected");
            statusLabel.setForeground(Color.RED);
            
            Timer timer = new Timer(1000, e -> System.exit(0));
            timer.setRepeats(false);
            timer.start();
            
        } catch (IOException e) {
            System.err.println("Error during disconnect: " + e.getMessage());
            System.exit(0);
        }
    }
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new ChatClientGUI());
    }
}
