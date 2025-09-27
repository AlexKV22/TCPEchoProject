import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class Server {
    private ServerSocket serverSocket;

    private void initServerSocket() {
        try {
            serverSocket = new ServerSocket(7);
            serverSocket.setSoTimeout(2000);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize server socket");
        }
    }

    public void startServer() {
        initServerSocket();
        while (!Thread.currentThread().isInterrupted()) {
            try (Socket socket = serverSocket.accept();
                 InputStream inputStream = socket.getInputStream();
                 BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                 OutputStream outputStream = socket.getOutputStream();
                 PrintWriter printWriter = new PrintWriter(outputStream, true))
            {
                String message;
                while((message = reader.readLine()) != null) {
                    printWriter.println(message);
                }
            }  catch (SocketTimeoutException e) {
                if (!Thread.currentThread().isInterrupted()) {
                    stopServer();
                }
            } catch (IOException e) {
                throw new RuntimeException("Could not accept connection");
            }
        }
    }

    public void stopServer() {
        try {
            serverSocket.close();
        } catch (IOException e) {
            throw new RuntimeException("Could not close server socket");
        }
    }
}
