import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PooledServer {
    private final int port;
    private final ExecutorService pool;

    public PooledServer(int port, int poolSize) {
        this.port = port;
        this.pool = Executors.newFixedThreadPool(poolSize);
    }

    public void start() {
        System.out.println("[server-pool] kører på port " + port + " (pool med faste tråde)");
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("[server-pool] accept fra " + socket.getRemoteSocketAddress());
                pool.submit(new ClientTask(socket));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
