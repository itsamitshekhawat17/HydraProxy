import java.net.ServerSocket;//it bascially accept new clinet and wait for client ,it does not communicate

import java.net.Socket;//it is communication channel , communicate both side , so it communicate with client

import java.io.PrintWriter;//used for sending data 

import java.io.BufferedReader;// used for reading data

import java.io.InputStreamReader; // convert bytes in characters

import java.io.IOException ;   // tells java that something is wrong 
public class Server{
    public void run() throws IOException{
        int port = 8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(10000);
        while(true){
            try{
            System.out.println("Server is listening on port:" +port);
            Socket acceptedConnection = socket.accept();
            System.out.println("Connected to " + acceptedConnection.getRemoteSocketAddress());
            PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream(),true);// here true represent autoflush
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
            toClient.println("Hello World from the server");
            toClient.close();
            fromClient.close();
            acceptedConnection.close();
            }catch(IOException ex){
                ex.printStackTrace();
            }


        }
    }

    public static void main(String[] args){
        Server server  = new Server();
        try{
            server.run();
        }catch(Exception ex){
            ex.printStackTrace();
        }

    }
}