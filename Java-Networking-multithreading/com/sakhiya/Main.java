package com.sakhiya; // Declares the package name for organizing classes

import java.io.BufferedReader; // Imports BufferedReader for reading text from input streams
import java.io.IOException; // Imports IOException for handling input/output exceptions
import java.io.InputStreamReader; // Imports InputStreamReader to convert byte streams to character streams
import java.io.PrintWriter; // Imports PrintWriter for writing formatted text to output streams
import java.net.ServerSocket; // Imports ServerSocket to create a server that listens for client connections
import java.net.Socket; // Imports Socket for client-server communication

public class Main{ // Declares the Main class

    public static void main(String[] args){ // Main method, entry point of the program

        // Try-with-resources: automatically closes serverSocket at the end of the block
        //ServerSocket Used on the server side. Listens for incoming client connection requests on a specific port (e.g., 5000).
        //Think of it as a receptionist waiting for someone to knock on the door.
        try(ServerSocket serverSocket = new ServerSocket(5000)){ // Creates a server socket listening on port 5000
            //Socket Used for actual communication between the server and a specific client. Once a client connects, the server creates a Socket object to talk to that client.
            //Think of it as the private phone line you use to talk to the person who just knocked.
           // serverSocket.accept() waits for a client to connect. When a client connects, it returns a new Socket object.
           // This Socket is used to send/receive data to/from that client.
            Socket socket = serverSocket.accept(); // Waits for a client to connect, returns a Socket object for communication
            System.out.println(("Client Connected")); // Prints a message when a client connects. Message local to the server

            // Creates a BufferedReader to read text from the client's input stream
            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream()) );  
            
            // Creates a PrintWriter to send text to the client, auto-flush enabled which means output is sent to the client immediately.
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            while (true){ // Infinite loop to keep communicating with the client

                String echoString = input.readLine(); // Reads a line of text sent by the client
                if(echoString == null || echoString.equals("exit")){ // Checks if the client sent "exit" or input is null
                    break; // Exits the loop if "exit" is received
                }
                // Sends back the received message with a prefix
                output.println("Echo from server: " + echoString);
            }          

        }
        // Catches and handles any IOExceptions that occur in the try block
        catch(IOException e){
            System.out.println("Server exception" + e.getMessage()); // Prints the exception message
        }

    }

}