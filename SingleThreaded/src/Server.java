import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public void run() {
        int port = 8010;
        ServerSocket socket = null;
        try {
            socket = new ServerSocket(port);
            socket.setSoTimeout(10000);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("server is listening on port: " + port);
        while (true) {

            try {
                Socket acceptedConnection = socket.accept();
                System.out.println("Connection accepted from Client " + acceptedConnection.getRemoteSocketAddress());

                // BufferedReader fromClient = new BufferedReader(
                // new InputStreamReader(acceptedConnection.getInputStream()));
                // String line = fromClient.readLine();
                // System.out.println("Message from Client: " + line);

                PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream());
                toClient.println("Hello from Server to " +
                        acceptedConnection.getRemoteSocketAddress());

                toClient.close();
                // fromClient.close();
                acceptedConnection.close();
            } catch (IOException e) {
                e.printStackTrace();
                break;
            }
        }

        try {
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.run();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}