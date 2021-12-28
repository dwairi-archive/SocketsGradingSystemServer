package mapper;

import domain.StudentCourse;
import dto.StudentCourseDTO;

import java.util.List;
import java.util.stream.Collectors;

public class StudentCourseMapper {

    public static StudentCourseDTO toStudentCourseDTO(StudentCourse studentCourse) {
        return new StudentCourseDTO(studentCourse.getCourse().getId(), studentCourse.getCourse().getName(), studentCourse.getGrade());
    }

    public static List<StudentCourseDTO> toStudentCourseDTO(List<StudentCourse> studentCourses) {
        return studentCourses.stream().map(StudentCourseMapper::toStudentCourseDTO).collect(Collectors.toList());
    }
}
