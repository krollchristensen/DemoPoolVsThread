public class ServerThreadMain {
    public static void main(String[] args) {
        ThreadPerClientServer server = new ThreadPerClientServer(5555);
        server.start();
    }
}
