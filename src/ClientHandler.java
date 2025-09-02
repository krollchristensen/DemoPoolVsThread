import java.io.*;
import java.net.Socket;

public class ClientHandler extends Thread {
    private final Socket socket;

    public ClientHandler(Socket socket) {
        super("client-" + socket.getPort());
        this.socket = socket;
    }

    @Override
    public void run() {
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            log("start");
            Thread.sleep(200); // simuler lidt arbejde
            String line = in.readLine();
            out.println("PONG fra " + getName());
            Thread.sleep(200);
            log("slut");

        } catch (Exception e) {
            log("fejl: " + e.getMessage());
        }
    }

    private void log(String msg) {
        System.out.printf("[handler] %-20s | %s%n", getName(), msg);
    }
}
