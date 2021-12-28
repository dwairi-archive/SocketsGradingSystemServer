import dto.LoginRequest;
import dto.Request;
import dto.Response;
import service.LoginService;
import service.StudentCourseService;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.SQLException;

import static dto.RequestAction.*;

public class Server {

    public static void main(String[] args) throws IOException, SQLException {

        LoginService loginService = new LoginService();
        StudentCourseService studentCourseService = new StudentCourseService();
        boolean isAuthenticated = false;

        try (ServerSocket serverSocket = new ServerSocket(8080);
             Socket socket = serverSocket.accept();
             ObjectOutputStream toClient = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream fromClient = new ObjectInputStream(socket.getInputStream());
        ) {

            while (!socket.isClosed()) {
                System.out.println("Listening");
                Request request = (Request) fromClient.readObject();
                if (request.getAction() == LOGIN) {
                    LoginRequest loginRequest = (LoginRequest) request.getPayload();
                    Response response = loginService.authenticate(loginRequest);
                    toClient.writeObject(response);
                    toClient.flush();
                    isAuthenticated = !response.isError();
                } else if (isAuthenticated) {
                    if (request.getAction() == SHOW_REGISTERED_COURSES) {
                        String studentId = (String) request.getPayload();
                        Response response = studentCourseService.findAllCourses(studentId);
                        toClient.writeObject(response);
                        toClient.flush();

                    } else if (request.getAction() == SHOW_COURSE_STATISTICS) {
                        String courseId = (String) request.getPayload();
                        Response response = studentCourseService.getCourseStatistics(courseId);
                        toClient.writeObject(response);
                        toClient.flush();
                    }
                } else {
                    Response response = new Response(true, "Not permitted", null);
                    toClient.writeObject(response);
                    toClient.flush();
                }


            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }


}
