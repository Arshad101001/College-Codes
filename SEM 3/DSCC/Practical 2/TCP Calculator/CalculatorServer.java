import java.io.*;
import java.net.*;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            // Create a ServerSocket that listens for client connections on port 5000
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Calculator Server Started...");

            // Wait for a client to connect to the server
            // The program pauses here until a client connection is established
            Socket socket = serverSocket.accept();
            System.out.println("Client Connected");

            // Create an output stream to send data/results to the client
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // Create an input stream to receive numbers and operator from the client
            DataInputStream in = new DataInputStream(socket.getInputStream());

            // Read the first number sent by the client
            double num1 = in.readDouble();

            // Read the second number sent by the client
            double num2 = in.readDouble();

            // Read the arithmetic operator sent by the client
            char op = in.readChar();

            // Variable to store the result of the calculation
            double result = 0;

            // Perform the required arithmetic operation based on the operator
            switch (op) {
                case '+':
                    result = num1 + num2;
                    break;

                case '-':
                    result = num1 - num2;
                    break;

                case '*':
                    result = num1 * num2;
                    break;

                case '/':
                    // Check whether the second number is zero before division
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        // Send an error message to the client if division by zero is attempted
                        out.writeUTF("Division by Zero Error");

                        // Close the client socket and server socket
                        socket.close();
                        serverSocket.close();

                        // Stop program execution
                        return;
                    }
                    break;

                default:
                    // Send an error message if the operator is not valid
                    out.writeUTF("Invalid Operator");

                    // Close the client socket and server socket
                    socket.close();
                    serverSocket.close();

                    // Stop program execution
                    return;
            }

            // Send the calculated result to the client
            out.writeUTF("Result = " + result);

            // Close the client connection
            socket.close();

            // Stop the server and release the port
            serverSocket.close();

        } catch (Exception e) {
            // Handle and display any input/output or network-related exceptions
            System.out.println(e);
        }
    }
}
