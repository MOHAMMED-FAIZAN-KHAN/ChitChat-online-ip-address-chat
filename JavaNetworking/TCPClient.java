import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("127.0.0.1", 5000);
             PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            output.println("Hello Server!");
            String response = input.readLine();
            if (response != null) {
                System.out.println("Server says: " + response);
            }
        } catch (IOException e) {
            System.out.println("Connection refused. Start TCPServer first.");
        }
    }
}
