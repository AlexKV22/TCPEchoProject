
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class Client {

    private Socket socket;

    private void initSocket() {
        try {
            socket = new Socket("localhost", 7);
        } catch (IOException e) {
            throw new RuntimeException("Error initializing socket", e);
        }
    }

    public void sendMessage() {
        initSocket();
        try
        {
            OutputStream outputStream = socket.getOutputStream();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream));
            bufferedWriter.write("Hello" + '\n');
            bufferedWriter.flush();
        } catch (IOException e) {
            throw new RuntimeException("Error send message", e);
        }
    }

    public String getAnswer() {
        StringBuilder stringBuilder = new StringBuilder();
        try (InputStream inputStream = socket.getInputStream();
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream)))
        {
            stringBuilder.append(bufferedReader.readLine());
        } catch (IOException e) {
            throw new RuntimeException("Error getting answer", e);
        }
        return stringBuilder.toString();
    }
}
