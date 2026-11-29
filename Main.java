import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

class Main{

    public static void main(String[] args) throws IOException{
        final int ADDR = 5000;
        final String HOST = "localhost";

        
        ServerSocket ss = new ServerSocket(ADDR);
        System.out.println("serversocket created");
        Socket s = ss.accept();
        System.out.println("socket accepts");
        DataInputStream is = new DataInputStream(s.getInputStream());
        System.out.println("what was read" + is.read());
        System.out.println("nothing was read by now");


        // das hier ist client side
        Socket socket = new Socket(HOST, ADDR);
        DataOutputStream os = new DataOutputStream(socket.getOutputStream());
         os.write(3);
        
        
    }
}
