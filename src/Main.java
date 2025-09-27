import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        Server server = new Server();
        Thread serverThread = new Thread(server::startServer);
        serverThread.start();

        ExecutorService executor = Executors.newFixedThreadPool(4);
        executor.submit(() -> {
            for (int i = 0; i < 10; i++) {
                Client client = new Client();
                client.sendMessage();
                String answer = client.getAnswer();
                System.out.println(answer);
            }
        });
        executor.close();
        serverThread.interrupt();
    }
}