package repository;

import domain.Course;
import domain.CourseRegistration;
import domain.Student;
import lombok.RequiredArgsConstructor;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

import static java.lang.Double.parseDouble;
import static java.lang.Integer.parseInt;
import static java.time.LocalDateTime.parse;

@RequiredArgsConstructor
public class CourseRegistrationRepository {

    private final DataSource dataSource;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public List<CourseRegistration> findAllByStudentNumber(String studentNumber) {
        try (Connection connection = dataSource.getConnection()) {

            String sql = "SELECT s.number, c.number, sc.grade, sc.id, sc.registered_at FROM course_registration sc " +
                    "INNER JOIN student s ON sc.student_id = s.id " +
                    "INNER JOIN course c ON sc.course_id = c.id " +
                    "WHERE s.number = ?";

            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, studentNumber);
            ResultSet resultSet = statement.executeQuery();

            List<CourseRegistration> courseRegistrations = new ArrayList<>();
            Student student = studentRepository.findByNumber(studentNumber).orElseThrow(NoSuchElementException::new);

            while (resultSet.next()) {
                Course course = courseRepository.findByNumber(resultSet.getString("c.number")).get();
                int id = parseInt(resultSet.getString("sc.id"));
                double grade = parseDouble(resultSet.getString("sc.grade"));
                CourseRegistration courseRegistration = CourseRegistration.builder()
                        .id(id).course(course).student(student).grade(grade).build();
                courseRegistrations.add(courseRegistration);
            }
            return courseRegistrations;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Collections.emptyList();
    }

    public List<CourseRegistration> findAllByCourseNumber(String courseNumber) {
        try (Connection connection = dataSource.getConnection()) {

            String sql = "SELECT s.number, c.number, sc.grade, sc.id, sc.registered_at FROM course_registration sc " +
                    "INNER JOIN student s ON sc.student_id = s.id " +
                    "INNER JOIN course c ON sc.course_id = c.id " +
                    "WHERE c.number = ?";

            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, courseNumber);
            ResultSet resultSet = statement.executeQuery();

            List<CourseRegistration> courseRegistrations = new ArrayList<>();
            Course course = courseRepository.findByNumber(courseNumber).orElseThrow(NoSuchElementException::new);

            while (resultSet.next()) {
                Student student = studentRepository.findByNumber(resultSet.getString("s.number")).get();
                int id = parseInt(resultSet.getString("sc.id"));
                double grade = parseDouble(resultSet.getString("sc.grade"));
                CourseRegistration courseRegistration = CourseRegistration.builder()
                        .id(id).course(course).student(student).grade(grade).build();
                courseRegistrations.add(courseRegistration);
            }
            return courseRegistrations;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Collections.emptyList();

    }

    public void save(CourseRegistration courseRegistration) {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "INSERT INTO course_registration (student_id, course_id, grade, registered_at) VALUES(?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, Integer.toString(courseRegistration.getStudent().getId()));
            statement.setString(2, Integer.toString(courseRegistration.getCourse().getId()));
            statement.setString(3, Double.toString(courseRegistration.getGrade()));
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
