package com.sakhiya;

import java.io.BufferedReader;
import java.io.IO;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;// Used only server side
import java.net.Socket;// Used on both client and server sides.
//Once a connection is made, both the server and client use a Socket to send and receive data.



public class DummyMultiThreadedServer {
    public static void main(String[] args){
        try (ServerSocket serverSocket= new ServerSocket(5000)){
            while(true){
            try(Socket socket = serverSocket.accept();)
            {
                System.out.println("Client is connected");// once connected send a confirmation
               socket.setSoTimeout(20000); //the .readline will block only 20 seconds
                // To retrieve information from the client
                //BufferReader reads a block of characters at a time and stores them in a buffer, which makes reading faster.

                BufferedReader input = new BufferedReader(
                    // It reads one character at a time, which is not very efficient for large input.
                    new InputStreamReader(socket.getInputStream())
                );
                //getOutputStream method is used to get a raw byte output stream.
                // if you want to write characters or formatted text, you need to wrap it using PrintWriter.
                PrintWriter output = new PrintWriter(socket.getOutputStream(),true);
                
                // respond to the client and continue input from the client
                while(true){
                    String ecoString = input.readLine();// This causes a lock if client does not input if the client deos not send exit. Anothet client cannot cannot be accepted so set up timeout
                    // Logs what the server received from the client.

                    System.out.println("Server got request data: " + ecoString);
                    if (ecoString.equals("exit")){
                        break;
                    }

                    System.out.println("Echo from server: " + ecoString);


            }
         } //The input and output streams will close automatically when the socket connection is closed
         catch(IOException e){
            System.out.println("Client socket resources closed here");
         }
        }
        }catch(IOException e){
            System.out.println("Server exception " + e.getMessage());
        }
    }

}
