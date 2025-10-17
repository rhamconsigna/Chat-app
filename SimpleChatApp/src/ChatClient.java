import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * ChatClient - Client application that connects to the chat server,
 * sends user messages, and receives messages from other clients.
 */
public class ChatClient {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 1234;
    
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private Scanner scanner;
    
    public ChatClient() {
        scanner = new Scanner(System.in);
    }
    
    public void start() {
        try {
            // Connect to the server
            System.out.println("🔗 Connecting to chat server...");
            socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
            System.out.println("✅ Connected to the server!\n");
            
            // Set up input and output streams
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            
            // Read username prompt from server
            String prompt = in.readLine();
            System.out.println(prompt);
            String username = scanner.nextLine();
            out.println(username);
            
            // Start a thread to listen for messages from the server
            Thread listenerThread = new Thread(new MessageListener());
            listenerThread.start();
            
            // Main thread: read user input and send to server
            System.out.println("💬 You can start chatting now. Type 'exit' to quit.\n");
            String message;
            while (scanner.hasNextLine()) {
                message = scanner.nextLine();
                
                // Check if user wants to exit
                if (message.equalsIgnoreCase("exit") || message.equalsIgnoreCase("/exit")) {
                    System.out.println("👋 Disconnecting from chat...");
                    break;
                }
                
                // Send message to server
                out.println(message);
            }
            
        } catch (UnknownHostException e) {
            System.err.println("❌ Server not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("❌ Connection error: " + e.getMessage());
        } finally {
            cleanup();
        }
    }
    
    /**
     * Inner class that listens for messages from the server
     */
    private class MessageListener implements Runnable {
        @Override
        public void run() {
            try {
                String message;
                while ((message = in.readLine()) != null) {
                    System.out.println(message);
                }
            } catch (IOException e) {
                System.err.println("⚠️ Connection to server lost.");
            }
        }
    }
    
    /**
     * Clean up resources before closing
     */
    private void cleanup() {
        try {
            if (scanner != null) scanner.close();
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
            System.out.println("✅ Disconnected successfully.");
        } catch (IOException e) {
            System.err.println("❌ Error during cleanup: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        ChatClient client = new ChatClient();
        client.start();
    }
}
