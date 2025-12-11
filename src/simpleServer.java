import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class simpleServer {
    public static void main(String[] args) throws Exception {
        int serverNum = 9999;
        final ServerSocket server = new ServerSocket(serverNum);
        System.out.println("Listening on port " + serverNum);

        while(true){
            Socket socket = server.accept();
            InputStreamReader reader = new InputStreamReader(socket.getInputStream());
            BufferedReader buffer = new BufferedReader(reader);

            String line = buffer.readLine();
            while (!line.isEmpty()) {
                System.out.println(line);
                line = buffer.readLine();
            }
        }
    }
}