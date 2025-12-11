import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;

public class simpleServerDate {
    public static void main(String[] args) throws Exception{
        int serverNum = 8081;
        final ServerSocket server = new ServerSocket(serverNum);
        System.out.println("Listening on port " + serverNum);

        while(true){
            try(Socket socket = server.accept()){
                Date today = new Date();
                String response = "HTTP/1.1 200 OK\r\n\r\n" + today;
                socket.getOutputStream().write(response.getBytes("UTF-8"));
            }
        }
    }
}
