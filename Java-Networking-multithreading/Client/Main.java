import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Main {


    public static void main(String[] args){

        // Try-with-resources: automatically closes socket and scanner when done
        try (
            // Create a socket to connect to the server running on localhost at port 5000//
                    // port number has to be the same for server and client as I am programming the server socket which is tha same port number server is listening. Check the API doc for the port to use

            Socket socket = new Socket("localhost", 5000);
            // Create a Scanner to read user input from the console (keyboard)
            Scanner scanner =  new Scanner(System.in); // moved to here to be closed in the try block to avoid resource leakage warning
        ) {
            // BufferedReader to read text sent from the server through the socket's input stream
            BufferedReader echoes = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
                
            // PrintWriter to send text to the server through the socket's output stream
            PrintWriter stringToEcho = new PrintWriter(socket.getOutputStream(), true);

            String echoString; // Will hold the user's input
            String response;   // Will hold the server's response
            // Loop to repeatedly prompt the user for input and send it to the server
            do {
                System.out.println("Enter string to be echoed: ");
                // Read a line of text from the user
                echoString = scanner.nextLine();
                // Send the user's input to the server
                stringToEcho.println(echoString);
                // If the user didn't type "exit", read and print the server's response
                if(echoString != null && !echoString.equals("exit")){
                    response = echoes.readLine(); // Read response from server
                    System.out.println(response); // Print server's response
                }
            } while (!echoString.equals("exit")); // Exit loop if user types "exit"

        } catch(IOException e){
            // Handle exceptions related to networking or I/O
            System.out.println("Client Error: " + e.getMessage());
        }finally{
            System.out.println("Client Disconnected");
        }

    }
    
}