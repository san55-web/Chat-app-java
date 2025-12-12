
import java.io.*;
import java.net.*;

public class ChatClient {
    public static void main(String[] args) {
        try {
            int port = 5000;
            String host = "localhost";
            Socket socket = new Socket(host, port);
            System.out.println("Connected to server!");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

            String serverMessage, clientMessage;

            while (true) {
                // Send message to server
                System.out.print("You: ");
                clientMessage = keyboard.readLine();
                out.println(clientMessage);

                if (clientMessage.equalsIgnoreCase("exit")) {
                    System.out.println("You left the chat.");
                    break;
                }

                // Receive reply
                serverMessage = in.readLine();
                System.out.println("Server: " + serverMessage);
            }

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}