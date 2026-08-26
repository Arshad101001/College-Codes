import java.net.*;
import java.util.Scanner;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            // Create a UDP socket for sending and receiving datagrams
            DatagramSocket socket = new DatagramSocket();

            // Get the IP address of the server running on the local machine
            InetAddress address = InetAddress.getByName("localhost");

            // Create Scanner object to take input from the user
            Scanner sc = new Scanner(System.in);

            // Ask the user to enter the first number
            System.out.println("Enter First Number: ");
            double num1 = sc.nextDouble();

            // Ask the user to enter the second number
            System.out.println("Enter Second Number: ");
            double num2 = sc.nextDouble();

            // Ask the user to enter the arithmetic operator
            System.out.println("Enter Operator (+, -, *, /): ");
            char op = sc.next().charAt(0);

            // Create a message containing both numbers and the operator
            // The values are separated by commas so the server can split them
            String message = num1 + "," + num2 + "," + op;

            // Convert the message string into bytes for transmission
            byte[] sendData = message.getBytes();

            // Create a UDP packet containing the calculator request
            // The packet is sent to the server at port 5000
            DatagramPacket sendPacket = new DatagramPacket(
                    sendData,
                    sendData.length,
                    address,
                    5000
            );

            // Send the calculator request to the server
            socket.send(sendPacket);

            // Create a byte array to store the response received from the server
            byte[] receiveData = new byte[1024];

            // Create a DatagramPacket to receive the server's response
            DatagramPacket receivePacket = new DatagramPacket(
                    receiveData,
                    receiveData.length
            );

            // Wait for and receive the result from the server
            socket.receive(receivePacket);

            // Convert the received byte data into a String
            String result = new String(
                    receivePacket.getData(),
                    0,
                    receivePacket.getLength()
            );

            // Display the result received from the server
            System.out.println(result);

            // Close the UDP socket
            socket.close();

            // Close the Scanner object
            sc.close();

        } catch (Exception e) {
            // Handle and display any network or input-related exceptions
            System.out.println(e);
        }
    }
}
