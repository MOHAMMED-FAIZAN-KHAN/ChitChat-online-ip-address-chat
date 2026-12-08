import java.io.*;
import java.net.*;

public class TCPClient {

    public static void main(String[] args) {

        try {

            String serverIP = "172.10.8.222";

            Socket socket = new Socket(serverIP, 5000);

            System.out.println("Connected to Server!");

            PrintWriter output =
                new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader input =
                new BufferedReader(
                    new InputStreamReader(
                        socket.getInputStream()));

            output.println("Hello Server!");

            String response = input.readLine();

            System.out.println("Server says: " + response);

            socket.close();

        } catch (IOException e) {

            System.out.println("Client Error: " + e);

        }
    }
}
