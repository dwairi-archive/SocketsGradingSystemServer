package repository;

import domain.Course;
import lombok.RequiredArgsConstructor;

import javax.sql.DataSource;
import java.sql.*;
import java.util.*;

import static java.lang.Integer.parseInt;

@RequiredArgsConstructor
public class CourseRepository {

    private final DataSource dataSource;

    public List<Course> findAll() {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "SELECT * FROM course";
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(sql);
            List<Course> courses = new ArrayList<>();
            while (rs.next()) {
                courses.add(Course.builder().id(parseInt(rs.getString("id"))).number(rs.getString("number"))
                        .name(rs.getString("name")).creditHours(parseInt(rs.getString("creditHours")))
                        .build());
            }
            return courses;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Collections.emptyList();
    }

    public Optional<Course> findByNumber(String number) {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "SELECT * FROM course WHERE number = ?";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, number);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                return Optional.of(Course.builder().id(parseInt(rs.getString("id")))
                        .number(rs.getString("number"))
                        .name(rs.getString("name"))
                        .creditHours(parseInt(rs.getString("credit_hours"))).build());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public void save(Course course) {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "INSERT INTO course (number, name, credit_hours) VALUE(?, ?, ?)";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, course.getNumber());
            statement.setString(2, course.getName());
            statement.setString(3, course.getCreditHours().toString());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
