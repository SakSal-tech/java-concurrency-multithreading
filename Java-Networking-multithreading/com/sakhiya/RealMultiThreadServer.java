package com.sakhiya;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;// Used only server side
import java.net.Socket;// Used on both client and server sides.
//Once a connection is made, both the server and client use a Socket to send and receive data.
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class RealMultiThreadServer {
    public static void main(String[] args){
         ExecutorService executorService = Executors.newCachedThreadPool();
        try (ServerSocket serverSocket= new ServerSocket(5000)){
            while(true){
            Socket socket = serverSocket.accept();
            
                System.out.println("Client is connected");// once connected send a confirmation
               socket.setSoTimeout(900_000); // 15 minutes
               executorService.submit(() -> handleClientRequest(socket));
               
               //the .readline will block only 20 seconds
         } //The input and output streams will close automatically when the socket connection is closed
         
        }catch(IOException e){
            System.out.println("Server exception " + e.getMessage());
        }
    }

    private static void handleClientRequest(Socket socket){

        try(socket;
                        // To retrieve information from the client
                //BufferReader reads a block of characters at a time and stores them in a buffer, which makes reading faster.
                BufferedReader input = new BufferedReader(
                    // It reads one character at a time, which is not very efficient for large input.
                    new InputStreamReader(socket.getInputStream())
                );
                //getOutputStream method is used to get a raw byte output stream.
                // if you want to write characters or formatted text, you need to wrap it using PrintWriter.
                PrintWriter response = new PrintWriter(socket.getOutputStream(),true);                

        ){
                            // respond to the client and continue input from the client
                while(true){
                    String ecoString = input.readLine();// This causes a lock if client does not input if the client deos not send exit. Anothet client cannot cannot be accepted so set up timeout
                    // Logs what the server received from the client.

                    System.out.println("Server got request data: " + ecoString);
                    if (ecoString.equals("exit")){
                        break;
                    }

                    response.println("Echo from server: " + ecoString);  //Send response to client


            }

        }catch(IOException e){
            System.out.println("Server exception" + e.getMessage());
        }

    }

}
