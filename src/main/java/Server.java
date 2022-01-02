import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.SQLException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    private final ExecutorService executorService;
    private static final int SERVER_PORT = 8080;

    public Server() {
        this.executorService = Executors.newFixedThreadPool(12);
    }

    public void start() {

        try (ServerSocket serverSocket = new ServerSocket(SERVER_PORT)){
            System.out.printf("Server has started at port %d\n", SERVER_PORT);
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client Connected...");
                executorService.submit(new Application(socket));
            }

        } catch (IOException | SQLException e) {
            e.printStackTrace();
        }

    }


}
