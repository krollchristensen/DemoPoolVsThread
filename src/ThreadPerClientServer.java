import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ThreadPerClientServer {
    private final int port;

    public ThreadPerClientServer(int port) {
        this.port = port;
    }

    public void start() {
        System.out.println("[server-thread] kører på port " + port + " (én tråd pr. klient)");
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("[server-thread] accept fra " + socket.getRemoteSocketAddress());
                new ClientHandler(socket).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
