import java.io.*;
import java.net.*;

/**
 * ClientHandler - Manages each connected client in a separate thread.
 * Handles receiving messages from the client and broadcasting to others.
 */
public class ClientHandler implements Runnable {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private String username;
    
    public ClientHandler(Socket socket) {
        this.socket = socket;
    }
    
    @Override
    public void run() {
        try {
            // Set up input and output streams
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            
            // Request username from the client
            out.println("Enter your username:");
            username = in.readLine();
            
            if (username == null || username.trim().isEmpty()) {
                username = "Anonymous";
            }
            
            System.out.println("👤 " + username + " joined the chat");
            
            // Notify all clients that a new user joined
            ChatServer.broadcastMessageToAll("📢 " + username + " joined the chat!");
            
            // Main loop: read messages from this client
            String message;
            while ((message = in.readLine()) != null) {
                // Check if user wants to exit
                if (message.equalsIgnoreCase("exit") || message.equalsIgnoreCase("/exit")) {
                    break;
                }
                
                // Ignore empty messages
                if (message.trim().isEmpty()) {
                    continue;
                }
                
                // Format and broadcast the message
                String formattedMessage = username + ": " + message;
                System.out.println("💬 " + formattedMessage);
                
                // Send to all other clients
                ChatServer.broadcastMessage(formattedMessage, this);
                
                // Also send back to sender as confirmation
                out.println(formattedMessage);
            }
            
        } catch (IOException e) {
            System.err.println("⚠️ Error handling client " + username + ": " + e.getMessage());
        } finally {
            // Clean up when client disconnects
            disconnect();
        }
    }
    
    /**
     * Send a message to this client
     */
    public void sendMessage(String message) {
        if (out != null) {
            out.println(message);
        }
    }
    
    /**
     * Close the connection and clean up resources
     */
    private void disconnect() {
        try {
            // Notify others that this user left
            if (username != null) {
                System.out.println("👋 " + username + " left the chat");
                ChatServer.broadcastMessageToAll("📢 " + username + " left the chat.");
            }
            
            // Remove from active clients list
            ChatServer.removeClient(this);
            
            // Close streams and socket
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
            
        } catch (IOException e) {
            System.err.println("❌ Error closing connection: " + e.getMessage());
        }
    }
    
    /**
     * Get the username of this client
     */
    public String getUsername() {
        return username;
    }
}
