import java.net.*;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();

        // retrieve the address of the server
        InetAddress ip = InetAddress.getByName("localhost");
        String msg = "Hi, How are you?";

        DatagramPacket sendPacket = new DatagramPacket(msg.getBytes(), msg.length(), ip, 1234);

        ds.send(sendPacket);

        ds.close();
    }
}