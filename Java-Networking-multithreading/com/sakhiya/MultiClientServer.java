package com.sakhiya; 

import java.io.IOException; // Imports IOException for handling input/output exceptions
import java.net.ServerSocket; // Imports ServerSocket to create a server that listens for client connections

public class MultiClientServer{ 

    public static void main(String[] args){ // Main method, entry point of the program

        // Try-with-resources: automatically closes serverSocket at the end of the block.ServerSocket Used on the server side. Listens for incoming client connection requests on a specific port (e.g., 5000).
        try(ServerSocket serverSocket = new ServerSocket(5000)){ // Creates a server socket listening on port 5000
            while (true){ // Infinite loop to keep communicating with the client
                // creating a new server socket. This time a new thread each time a new echoer of the Echeor run method. Server soceket.accept() Returns a socket for te client
                new Echoer((serverSocket.accept())).start();
            }          

        } // Catches and handles any IOExceptions that occur in the try block
        catch(IOException e){
            System.out.println("Server exception" + e.getMessage()); // Prints the exception message
        }

    }

}