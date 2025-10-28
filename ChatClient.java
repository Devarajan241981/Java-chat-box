import java.io.*;
import java.net.*;

public class ChatClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000)) {
            System.out.println("Connected to server.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

            String fromServer, fromUser;

            while (true) {
                fromServer = in.readLine();
                if (fromServer == null || fromServer.equalsIgnoreCase("exit")) {
                    System.out.println("Server disconnected.");
                    break;
                }
                System.out.println("Server: " + fromServer);

                System.out.print("Client: ");
                fromUser = userInput.readLine();
                out.println(fromUser);
                if (fromUser.equalsIgnoreCase("exit")) {
                    System.out.println("Client closed the connection.");
                    break;
                }
            }
            socket.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
