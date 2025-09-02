public class LoadMain {
    public static void main(String[] args) throws Exception {
        LoadClient client = new LoadClient("127.0.0.1", 5555, 200, 20);
        client.run();
    }
}
