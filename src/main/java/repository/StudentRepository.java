package repository;

import domain.Student;
import lombok.RequiredArgsConstructor;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import static java.lang.Integer.parseInt;

@RequiredArgsConstructor
public class StudentRepository {

    private final DataSource dataSource;

    public Optional<Student> findByNumber(String number) {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "SELECT * FROM student WHERE number = ?";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, number);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return Optional.of(Student.builder()
                        .id(parseInt(resultSet.getString("id")))
                        .number(resultSet.getString("number"))
                        .firstname(resultSet.getString("firstname"))
                        .lastname(resultSet.getString("lastname"))
                        .email(resultSet.getString("email"))
                        .password(resultSet.getString("password"))
                        .major(resultSet.getString("major"))
                        .level(parseInt(resultSet.getString("level")))
                        .build());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public void save(Student student) {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "INSERT INTO student (firstname, lastname, number, password, email, major, level) VALUES(?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, student.getFirstname());
            statement.setString(2, student.getLastname());
            statement.setString(3, student.getNumber());
            statement.setString(3, student.getPassword());
            statement.setString(3, student.getEmail());
            statement.setString(3, student.getMajor());
            statement.setString(3, Integer.toString(student.getLevel()));
            statement.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
