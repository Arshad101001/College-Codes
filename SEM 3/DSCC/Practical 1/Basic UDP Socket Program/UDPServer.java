//WAP to establish connection between client and server application through UDP

import java.net.*;

class UDPServer {
    public static void main(String[] args) throws Exception {
        // Step - 1 Create DatagramSocket Object
        DatagramSocket ds = new DatagramSocket(1234);

        // Step - 2 Create a space for client's request
        byte[] buffer = new byte[1024];

        // Step - 3 create DatagramPacket Object for holding client request
        DatagramPacket inPacket = new DatagramPacket(buffer, buffer.length);

        // Step - 4 always the server accepts the request in the form Object
        ds.receive(inPacket);

        // Step - 5 retrive the packets
        String msg = new String(inPacket.getData(), 0, inPacket.getLength());

        System.out.println("Message from client: " + msg);

        ds.close();
    }
}
