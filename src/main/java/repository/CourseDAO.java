package repository;

import domain.Course;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

public class CourseDAO {

    private final DataSource dataSource;

    public CourseDAO(DataSource dataSource) {
        this.dataSource = Objects.requireNonNull(dataSource);
    }

    public void add(Course course) throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "INSERT INTO courses (id, name) VALUE(?, ?)";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, course.getId());
            statement.setString(2, course.getName());
            statement.executeUpdate();
            System.out.println("Added New Course");
        }
    }

    public Course findById(String id) {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "SELECT * FROM courses WHERE id = ?";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new Course(resultSet.getString("id"), resultSet.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


}
