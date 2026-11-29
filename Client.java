import java.io.*;
import java.net.*;

public class Client {
    public Client(String addr, int port) throws IOException
    {
            // Establish connection
            Socket s = new Socket(addr, port);
            System.out.println("Connecteddddddddddddddddddddddd");

            // Read input from terminal
            BufferedReader in = new BufferedReader(
                new InputStreamReader(System.in));

            // Send data to server
            DataOutputStream out = new DataOutputStream(s.getOutputStream());
                out.writeUTF(in.readLine());
    }
    public static void main(String[] args)throws IOException
    {
        new Client("127.0.0.1", 5000);
    }
}