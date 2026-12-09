import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java ChatClient <server-ip> [port]");
            System.out.println("Example: java ChatClient 172.10.8.217 6000");
            return;
        }

        String serverIP = args[0];
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 6000;

        try (Socket socket = new Socket(serverIP, port);
             BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Connected to " + serverIP + " on port " + port);
            System.out.println("Type 'exit' to close the chat.");

            Thread receiveThread = new Thread(() -> {
                try {
                    String message;
                    while ((message = input.readLine()) != null) {
                        System.out.println("Friend: " + message);
                        if ("exit".equalsIgnoreCase(message)) {
                            break;
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Connection closed.");
                }
            });
            receiveThread.start();

            String message;
            while ((message = keyboard.readLine()) != null) {
                output.println(message);
                if ("exit".equalsIgnoreCase(message)) {
                    break;
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid port number.");
        } catch (IOException e) {
            System.out.println("Connection failed: " + e.getMessage());
            System.out.println("Check the server IP, port, firewall, and that both computers use the same network.");
        }
    }
}
