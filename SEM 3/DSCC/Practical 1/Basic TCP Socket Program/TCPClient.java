import java.net.*; // for Socket class
import java.io.*;

public class TCPClient {
    public static void main(String[] args) throws Exception {

        // Step 1: Connect to server
        Socket link = new Socket("localhost", 1234); // client is requesting for connnection
        
        // Step 2: Create output stream
        DataOutputStream dos = new DataOutputStream(link.getOutputStream());
        
        // Step 3: Send message
        dos.writeUTF("Hello Server, I am client!!!");
        
        // Step 4: Close connection
        dos.close();
        link.close();
    }
}