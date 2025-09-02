import java.io.*;
import java.net.Socket;

public class ClientTask implements Runnable {
    private final Socket socket;

    public ClientTask(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            log("start");
            Thread.sleep(200);
            String line = in.readLine();
            out.println("PONG fra " + Thread.currentThread().getName());
            Thread.sleep(200);
            log("slut");

        } catch (Exception e) {
            log("fejl: " + e.getMessage());
        }
    }

    private void log(String msg) {
        System.out.printf("[task   ] %-20s | %s%n", Thread.currentThread().getName(), msg);
    }
}
