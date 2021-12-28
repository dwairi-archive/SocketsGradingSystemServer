package service;

import config.AppConfig;
import domain.Course;
import dto.CourseStatisticsDTO;
import dto.Response;
import dto.StudentCourseDTO;
import repository.CourseDAO;
import repository.StudentCourseDAO;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

import static mapper.StudentCourseMapper.toStudentCourseDTO;

public class StudentCourseService {

    private final StudentCourseDAO studentCourseDAO;
    private final CourseDAO courseDAO;

    public StudentCourseService() throws SQLException {
        this.studentCourseDAO = new StudentCourseDAO(AppConfig.getMySqlDataSource());
        this.courseDAO = new CourseDAO(AppConfig.getMySqlDataSource());
    }

    public Response findAllCourses(String studentId) throws SQLException {
        List<StudentCourseDTO> studentCourses = toStudentCourseDTO(studentCourseDAO.findAll(studentId));
        return new Response(false, null, studentCourses);
    }


    public Response getCourseStatistics(String courseId) throws SQLException {
        Course course = courseDAO.findById(courseId);
        List<Double> grades = studentCourseDAO.getCourseGrades(course.getId());
        double avg = calculateAverage(grades);
        double median = calculateMedian(grades);
        double highestMark = grades.stream().max(Double::compareTo).orElse(0.0);
        double lowestMark = grades.stream().min(Double::compareTo).orElse(0.0);

        CourseStatisticsDTO statistics = CourseStatisticsDTO.builder()
                .number(courseId)
                .name(course.getName())
                .gradesAvg(avg)
                .median(median)
                .highestMark(highestMark)
                .lowestMark(lowestMark)
                .build();

        return new Response(false, null, statistics);
    }

    private double calculateMedian(List<Double> grades) {
        Collections.sort(grades);
        int size = grades.size();
        if (size % 2 == 0)
            return (grades.get(size / 2) + grades.get(size / 2 - 1)) / 2;
        return grades.get(size / 2);
    }

    private double calculateAverage(List<Double> grades) {
        return grades.stream().mapToDouble(x -> x).average().orElse(Double.NaN);
    }
}
