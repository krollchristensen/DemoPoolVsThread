import java.io.*;
import java.net.Socket;
import java.util.concurrent.*;

public class LoadClient {
    private final String host;
    private final int port;
    private final int totalClients;
    private final int concurrency;

    public LoadClient(String host, int port, int totalClients, int concurrency) {
        this.host = host;
        this.port = port;
        this.totalClients = totalClients;
        this.concurrency = concurrency;
    }

    public void run() throws InterruptedException {
        System.out.println("[load] starter med " + totalClients + " klienter, concurrency=" + concurrency);
        long t0 = System.currentTimeMillis();

        ExecutorService exec = Executors.newFixedThreadPool(concurrency);
        CountDownLatch latch = new CountDownLatch(totalClients);

        for (int i = 0; i < totalClients; i++) {
            exec.submit(() -> {
                try (Socket s = new Socket(host, port);
                     BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                     PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {

                    out.println("PING");
                    String resp = in.readLine();
                    // System.out.println(resp); // slå til hvis du vil se svarene

                } catch (IOException e) {
                    System.err.println("[load] fejl: " + e.getMessage());
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        exec.shutdown();
        long dt = System.currentTimeMillis() - t0;
        System.out.println("[load] færdig på " + dt + " ms");
    }
}
