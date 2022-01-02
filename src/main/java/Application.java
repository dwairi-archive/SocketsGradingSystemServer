import config.AppConfig;
import dto.LoginRequest;
import dto.Request;
import dto.Response;
import service.LoginService;
import service.CourseRegistrationService;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.SQLException;
import java.util.Objects;

public class Application implements Runnable {

    private final Socket socket;
    private final LoginService loginService;
    private final CourseRegistrationService courseRegistrationService;
    private boolean isConnectionAuthenticated;
    private final ObjectOutputStream toClient;
    private final ObjectInputStream fromClient;
    private final Response NOT_PERMITTED_RESPONSE;

    public Application(Socket socket) throws SQLException, IOException {
        this.socket = socket;
        this.loginService = AppConfig.loginService();
        this.courseRegistrationService = AppConfig.courseRegistrationService();
        this.isConnectionAuthenticated = false;
        this.toClient = new ObjectOutputStream(socket.getOutputStream());
        this.fromClient = new ObjectInputStream(socket.getInputStream());
        this.NOT_PERMITTED_RESPONSE = new Response(true, "Not permitted", null);
    }

    @Override
    public void run() {
        try (socket) {
            while (true) {
                Request request = Objects.requireNonNull(readIncomingRequest());
                Response response;
                switch (request.getAction()) {
                    case LOGIN:
                        response = loginHandler(request);
                        break;
                    case SHOW_REGISTERED_COURSES:
                        response = showRegisteredCoursesHandler(request);
                        break;
                    case SHOW_COURSE_STATISTICS:
                        response = showCourseStatisticsHandler(request);
                        break;
                    default:
                        response = NOT_PERMITTED_RESPONSE;
                }

                toClient.writeObject(response);
                toClient.flush();
            }
        } catch (IOException | SQLException e) {
            e.printStackTrace();
        }
    }

    private Request readIncomingRequest() {
        try {
            return (Request) fromClient.readObject();
        } catch (EOFException e) {
            System.out.println("Client Disconnected");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Response loginHandler(Request request) {
        LoginRequest loginRequest = (LoginRequest) request.getPayload();
        Response response = loginService.authenticate(loginRequest);
        isConnectionAuthenticated = !response.isError();
        return response;
    }

    private Response showRegisteredCoursesHandler(Request request) throws SQLException {
        if (!isConnectionAuthenticated) {
            return NOT_PERMITTED_RESPONSE;
        }
        String studentNumber = (String) request.getPayload();
        return courseRegistrationService.findAllCourses(studentNumber);
    }

    private Response showCourseStatisticsHandler(Request request) throws SQLException {
        if (!isConnectionAuthenticated) {
            return NOT_PERMITTED_RESPONSE;
        }
        String courseId = (String) request.getPayload();
        return courseRegistrationService.findCourseSummary(courseId);
    }

}
