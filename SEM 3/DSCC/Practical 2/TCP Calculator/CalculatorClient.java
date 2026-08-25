import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            // Connect to the calculator server running on localhost at port 5000
            Socket socket = new Socket("localhost", 5000);

            // Create an output stream to send numbers and operator to the server
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            // Create an input stream to receive the calculation result from the server
            DataInputStream in = new DataInputStream(socket.getInputStream());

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

            // Send the first number to the server
            out.writeDouble(num1);

            // Send the second number to the server
            out.writeDouble(num2);

            // Send the selected operator to the server
            out.writeChar(op);

            // Receive the calculation result or error message from the server
            String result = in.readUTF();

            // Display the result received from the server
            System.out.println(result);

            // Close the socket connection
            socket.close();

            // Close the Scanner object
            sc.close();

        } catch (Exception e) {
            // Handle and display any input/output or network-related exceptions
            System.out.println(e);
        }
    }
}
