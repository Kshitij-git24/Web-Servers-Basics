
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {

    // Functional Interface
    public Consumer<Socket> getConsumer() {
        return (clientSocket) -> {
            try {

                System.out.println("Accepted connection from Client: " + clientSocket.getRemoteSocketAddress());

                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true);
                toClient.println("Hello from Server to Client: " + clientSocket.getRemoteSocketAddress());

                // BufferedReader fromClient = new BufferedReader(new
                // InputStreamReader(clientSocket.getInputStream()));
                // System.out.println("Client's message: " + fromClient.readLine());
                
                toClient.close();
                // fromClient.close();
                clientSocket.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }

    public static void main(String[] args) throws IOException {

        // Code to start your server here

        int port = 8010;

        // We have to create an instance in order to call the getConsumer method, as, it
        // is not static.
        Server server = new Server();

        ServerSocket serverSocket = new ServerSocket(port);
        serverSocket.setSoTimeout(10000);
        System.out.println("Multithreaded Server is listening on " + port);

        while (true) {
            try {
                Socket acceptedSocket = serverSocket.accept();
                Thread thread = new Thread(() -> server.getConsumer().accept(acceptedSocket));
                thread.start();

            } catch (Exception e) {
                e.printStackTrace();
                break;
            }
        }
        serverSocket.close();
    }
}