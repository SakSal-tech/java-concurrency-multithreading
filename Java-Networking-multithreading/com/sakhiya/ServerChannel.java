package com.sakhiya;

import java.io.IOException;
//Signals that an I/O exception of some sort has occurred. This class is the general class of exceptions produced by failed or interrupted I/O operations.
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;

public class ServerChannel {
    public static void main(String[] args ){
        // I had this error ServerSocketChannel error: cannot be resolved to a type
        // ServerSocketChannel.open() is a static method, not a constructor, and should not be preceded by new.
        try(ServerSocketChannel serverChannel =  ServerSocketChannel.open()){
            serverChannel.socket().bind(new InetSocketAddress(5000));
            System.out.println("Server is listening on port " +
                serverChannel.socket().getLocalPort());
            while(true){
                SocketChannel clientChannel = serverChannel.accept();
                System.out.printf("Client %s connected%n ", clientChannel.socket().getRemoteSocketAddress());
                            ByteBuffer buffer = ByteBuffer.allocate(1024);// standard buffer size 1024 2 to the power of 10 for hard desk sector size. Instead of Buffer reader chooses the size, allocate enables you to choose the buffer size
                SocketChannel channel = clientChannel;// create another socket channel to create more channels 
                int readBytes = channel.read(buffer);// cannot be more the max
                if(readBytes > 0){
                    buffer.flip(); // flip the state from writetable to readable
                    channel.write(ByteBuffer.wrap("Echo from Server: ".getBytes()));//Before writing back data to the channel, print echo using wrap is static method
                    // read the data in the buffer
                    while(buffer.hasRemaining()){
                        channel.write(buffer);

                    }buffer.clear();
                }else if (readBytes == -1){
                    //%n → Use in printf (platform-safe newline). \n  Use in print / println (works but less portable).
                    System.out.printf("Connection to %s lost%n",
                     channel.socket().getRemoteSocketAddress());
                    channel.close();

                }

            }
            
        } catch(IOException e){
            System.out.println("Server exception" + e.getMessage());
        }
    }

}
