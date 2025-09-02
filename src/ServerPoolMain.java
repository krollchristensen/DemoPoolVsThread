public class ServerPoolMain {
    public static void main(String[] args) {
        PooledServer server = new PooledServer(5555, 10); // pool på 10 tråde
        server.start();
    }
}
