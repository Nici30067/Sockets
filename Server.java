import java.net.*;
import java.io.*;

public class Server {
    // Constructor with port
    public Server(int port)throws IOException {
      
        // Starts server and waits for a connection
            ServerSocket ss = new ServerSocket(port);
            System.out.println("Server started");

            System.out.println("Waiting for a client ...");

            Socket s = ss.accept();
            System.out.println("Client accepted");

            // Takes input from the client socket
            DataInputStream in = new DataInputStream(
                s.getInputStream()
            );
                System.out.println(in.readUTF());
    }
    public static void main(String args[])throws IOException
    {
       new Server(5000);
    }
}