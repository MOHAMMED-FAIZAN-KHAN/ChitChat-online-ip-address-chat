import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {
    public static void main(String[] args) {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 6000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Chat server started on port " + port);
            System.out.println("Waiting for a friend to connect...");

            try (Socket socket = serverSocket.accept();
                 BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in))) {

                System.out.println("Friend connected: " + socket.getInetAddress().getHostAddress());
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
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid port number.");
        } catch (IOException e) {
            System.out.println("Chat server error: " + e.getMessage());
        }
    }
}
