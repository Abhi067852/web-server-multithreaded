package threadPool;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class Server {
    private final ExecutorService threadPool;

    public Server(int threadPoolSize) {
        this.threadPool = Executors.newFixedThreadPool(threadPoolSize);

    }


    public Consumer<Socket> getConsumer() {
        return (clientSocket) -> {
            try{
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
                toClient.println("Hello from the server");
                toClient.close();
                clientSocket.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        };
    }

    public static void main(String[] args) {
        int port =8080;

        try {
            ServerSocket serverSocket  = new ServerSocket(port);
            serverSocket.setSoTimeout(10000);
            Server server = new Server(100);

            while(true) {
                Socket acceptedSocket = serverSocket.accept();
                server.threadPool.execute(()->server.getConsumer().accept(acceptedSocket));
            }
        }
        catch (Exception ex){
            ex.printStackTrace();
        }

    }
}
