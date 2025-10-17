import java.io.*;
import java.net.*;
import java.util.*;

/**
 * ChatServer - Main server class that listens for client connections
 * and manages message broadcasting to all connected clients.
 */
public class ChatServer {
    private static final int PORT = 1234;
    private static Set<ClientHandler> clientHandlers = Collections.synchronizedSet(new HashSet<>());
    
    public static void main(String[] args) {
        System.out.println("💬 Chat Server Starting...");
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("✅ Server running on port " + PORT);
            System.out.println("⏳ Waiting for clients to connect...\n");
            
            while (true) {
                // Accept incoming client connections
                Socket clientSocket = serverSocket.accept();
                System.out.println("🔗 New client connected: " + clientSocket.getInetAddress());
                
                // Create a new handler for this client
                ClientHandler clientHandler = new ClientHandler(clientSocket);
                clientHandlers.add(clientHandler);
                
                // Start a new thread for this client
                Thread thread = new Thread(clientHandler);
                thread.start();
            }
            
        } catch (IOException e) {
            System.err.println("❌ Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Broadcast a message to all connected clients
     */
    public static void broadcastMessage(String message, ClientHandler sender) {
        synchronized (clientHandlers) {
            for (ClientHandler client : clientHandlers) {
                if (client != sender) {
                    client.sendMessage(message);
                }
            }
        }
    }
    
    /**
     * Broadcast a message to all connected clients including the sender
     */
    public static void broadcastMessageToAll(String message) {
        synchronized (clientHandlers) {
            for (ClientHandler client : clientHandlers) {
                client.sendMessage(message);
            }
        }
    }
    
    /**
     * Remove a client handler from the active clients list
     */
    public static void removeClient(ClientHandler clientHandler) {
        clientHandlers.remove(clientHandler);
        System.out.println("📉 Active clients: " + clientHandlers.size());
    }
}
