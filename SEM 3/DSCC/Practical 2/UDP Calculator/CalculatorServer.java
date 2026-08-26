import java.net.*;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            // Create a UDP socket and bind it to port 5000
            DatagramSocket socket = new DatagramSocket(5000);

            System.out.println("Calculator UDP Server Started...");
            System.out.println("Waiting for client...");

            // Create a byte array to store the data received from the client
            byte[] receiveData = new byte[1024];

            // Create a DatagramPacket to receive the client's data
            DatagramPacket receivePacket = new DatagramPacket(
                    receiveData,
                    receiveData.length
            );

            // Wait for and receive a UDP packet from the client
            socket.receive(receivePacket);

            // Convert the received byte data into a String
            String message = new String(
                    receivePacket.getData(),
                    0,
                    receivePacket.getLength()
            );

            // Split the received message using comma as the delimiter
            String[] data = message.split(",");

            // Extract the first number from the received data
            double num1 = Double.parseDouble(data[0]);

            // Extract the second number from the received data
            double num2 = Double.parseDouble(data[1]);

            // Extract the arithmetic operator
            char op = data[2].charAt(0);

            // Variable to store the calculation result
            double result = 0;

            // Variable to store the response that will be sent to the client
            String response;

            // Perform the calculation based on the received operator
            switch (op) {
                case '+':
                    result = num1 + num2;
                    response = "Result = " + result;
                    break;

                case '-':
                    result = num1 - num2;
                    response = "Result = " + result;
                    break;

                case '*':
                    result = num1 * num2;
                    response = "Result = " + result;
                    break;

                case '/':
                    // Check if the second number is zero before performing division
                    if (num2 != 0) {
                        // Perform division
                        result = num1 / num2;
                        response = "Result = " + result;
                    } else {
                        // Return an error message for division by zero
                        response = "Division by Zero Error";
                    }
                    break;

                default:
                    // Return an error message for an unsupported operator
                    response = "Invalid Operator";
            }

            // Convert the response string into bytes for transmission
            byte[] sendData = response.getBytes();

            // Create a UDP packet containing the response
            // Send it back to the same IP address and port from which the request was received
            DatagramPacket sendPacket = new DatagramPacket(
                    sendData,
                    sendData.length,
                    receivePacket.getAddress(),
                    receivePacket.getPort()
            );

            // Send the response packet back to the client
            socket.send(sendPacket);

            // Display the client's request and the server's response
            System.out.println("Client request: " + message);
            System.out.println("Response sent: " + response);

            // Close the UDP socket
            socket.close();

        } catch (Exception e) {
            // Handle and display any network or data-processing exceptions
            System.out.println(e);
        }
    }
}
