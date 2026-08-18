import java.io.*;
import java.net.*; // for ServerSocket and Socket

public class TCPServer {
    public static void main(String[] args) throws Exception {
        // Step-1 : create a Server with a specific port number
        ServerSocket serv = new ServerSocket(1234);
        
        // Step-2 : keep the server in waiting stage
        Socket link = serv.accept();
        
        // Step-3 : Read message from client
        DataInputStream dis = new DataInputStream(link.getInputStream());
        String msg = dis.readUTF();

        // Step-4 : Display message
        System.out.println("Message from Client: " + msg);

        // Step-5 : Close Connection
        dis.close();
        link.close();
        serv.close();
    }
}