package Exercise35;

import java.io.*;
import java.net.*;

public class Server {

    // port number for the server to listen on
    private static final int PORT = 9876;

    public static void main(String[] args) {
        System.out.println("=== TCP Server Starting on port " + PORT + " ===");

        try (ServerSocket serverSock = new ServerSocket(PORT)) {
            System.out.println("Waiting for a client to connect...");

            // accept a single client connection (blocking call)
            try (Socket clientSock = serverSock.accept()) {
                System.out.println("Client connected: " + clientSock.getInetAddress().getHostAddress());

                // set up input and output streams
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(clientSock.getInputStream()));
                PrintWriter writer = new PrintWriter(
                        clientSock.getOutputStream(), true);

                // read message from client
                String incoming = reader.readLine();
                System.out.println("Received from client: " + incoming);

                // send a response back
                String response = "Server says: Hello, client! Your message was " + incoming.length() + " chars.";
                writer.println(response);
                System.out.println("Sent response: " + response);
            }

        } catch (IOException ex) {
            System.err.println("Server error: " + ex.getMessage());
        }

        System.out.println("=== Server shutting down ===");
    }
}
