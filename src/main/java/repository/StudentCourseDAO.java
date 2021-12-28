package repository;

import config.AppConfig;
import domain.Course;
import domain.Student;
import domain.StudentCourse;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class StudentCourseDAO {

    private final DataSource dataSource;
    private final StudentsDAO studentsDAO;
    private final CourseDAO courseDAO;

    public StudentCourseDAO(DataSource dataSource) throws SQLException {
        this.dataSource = dataSource;
        this.studentsDAO = new StudentsDAO(AppConfig.getMySqlDataSource());
        this.courseDAO = new CourseDAO(AppConfig.getMySqlDataSource());
    }

    public List<StudentCourse> findAll(String studentId) throws SQLException {
        try (Connection connection = dataSource.getConnection()) {

            String sql = "SELECT c.id, sc.grade FROM students_courses sc " +
                    "INNER JOIN students s ON sc.student_id = s.id " +
                    "INNER JOIN courses c ON sc.course_id = c.id " +
                    "WHERE s.id = ?";

            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, studentId);
            ResultSet resultSet = statement.executeQuery();

            List<StudentCourse> studentCourses = new ArrayList<>();
            Student student = studentsDAO.findById(studentId).orElseThrow(NoSuchElementException::new);

            while (resultSet.next()) {
                Course course = courseDAO.findById(resultSet.getString("c.id"));
                double grade = Double.parseDouble(resultSet.getString("sc.grade"));
                studentCourses.add(new StudentCourse(student, course, grade));
            }

            return studentCourses;
        }
    }

    public void add(StudentCourse studentCourse) throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "INSERT INTO students_courses (student_id, course_id, grade) VALUES(?, ?, ?)";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, studentCourse.getStudent().getId());
            statement.setString(2, studentCourse.getCourse().getId());
            statement.setString(3, String.valueOf(studentCourse.getGrade()));
            statement.executeUpdate();
        }
    }

    public List<Double> getCourseGrades(String courseId) throws SQLException {
        try (Connection connection = dataSource.getConnection()) {
            String sql = "SELECT grade FROM students_courses grade WHERE course_id = ?";
            PreparedStatement statement = connection.prepareCall(sql);
            statement.setString(1, courseId);
            ResultSet set = statement.executeQuery();
            List<Double> grades = new ArrayList<>();
            while (set.next()) {
                grades.add(Double.parseDouble(set.getString("grade")));
            }
            return grades;
        }
    }

}
