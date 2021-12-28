package repository;

import domain.Student;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;
import java.util.Optional;

public class StudentsDAO {

    private final DataSource dataSource;

    public StudentsDAO(DataSource dataSource) {
        this.dataSource = Objects.requireNonNull(dataSource);
    }

    public Optional<Student> findById(String id) {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "SELECT * FROM students WHERE id = ?";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return Optional.of(Student.builder()
                        .id(resultSet.getString("id"))
                        .firstname(resultSet.getString("firstname"))
                        .lastname(resultSet.getString("lastname"))
                        .password(resultSet.getString("password"))
                        .build());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public void add(Student student) throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "INSERT INTO students (firstname, lastname, password) VALUES(?, ?, ?)";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, student.getFirstname());
            statement.setString(2, student.getLastname());
            statement.setString(3, student.getPassword());
            statement.executeUpdate();
            System.out.println("Added New Student");
        }
    }

    public boolean existsById(String studentId) throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "SELECT * FROM students WHERE students.id = ?";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, studentId);
            ResultSet resultSet = statement.executeQuery();
            return resultSet.next();
        }
    }
}
