package config;

import com.mysql.cj.jdbc.MysqlDataSource;
import repository.CourseRegistrationRepository;
import repository.CourseRepository;
import repository.StudentRepository;
import service.CourseRegistrationService;
import service.LoginService;

import javax.sql.DataSource;
import java.sql.SQLException;

public class AppConfig {

    public static DataSource dataSource() {
        MysqlDataSource dataSource = new MysqlDataSource();
        dataSource.setServerName("localhost");
        dataSource.setDatabaseName("grading_system");
        dataSource.setUser("root");
        dataSource.setPassword("");
        try {
            dataSource.setUseSSL(false);
            dataSource.setAllowPublicKeyRetrieval(true);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dataSource;
    }

    public static StudentRepository studentRepository() {
        return new StudentRepository(dataSource());
    }

    public static CourseRepository courseRepository() {
        return new CourseRepository(dataSource());
    }

    public static CourseRegistrationRepository courseRegistrationRepository() {
        return new CourseRegistrationRepository(dataSource(), studentRepository(), courseRepository());
    }

    public static LoginService loginService() {
        return new LoginService(studentRepository());
    }

    public static CourseRegistrationService courseRegistrationService() {
        return new CourseRegistrationService(courseRegistrationRepository(), courseRepository());
    }

}
