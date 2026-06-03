package Exercise35;

import java.io.*;
import java.net.*;

public class Client {

    private static final String HOST = "localhost";
    private static final int PORT = 9876;

    public static void main(String[] args) {
        System.out.println("=== TCP Client Starting ===");

        try (Socket socket = new Socket(HOST, PORT)) {
            System.out.println("Connected to server at " + HOST + ":" + PORT);

            // set up streams for communication
            PrintWriter writer = new PrintWriter(
                    socket.getOutputStream(), true);
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            // send a message to the server
            String outgoing = "Hey server, this is the client!";
            writer.println(outgoing);
            System.out.println("Sent: " + outgoing);

            // read the server's reply
            String reply = reader.readLine();
            System.out.println("Server replied: " + reply);

        } catch (IOException ex) {
            System.err.println("Client error: " + ex.getMessage());
        }

        System.out.println("=== Client disconnecting ===");
    }
}
