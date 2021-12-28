package mapper;

import domain.Student;
import dto.StudentDTO;

import java.util.List;
import java.util.stream.Collectors;

public class StudentMapper {

    public static StudentDTO toStudentDTO(Student student) {
        return new StudentDTO(student.getId(), student.getFirstname(), student.getLastname());
    }

    public static List<StudentDTO> toStudentDTO(List<Student> students) {
        return students.stream().map(StudentMapper::toStudentDTO).collect(Collectors.toList());
    }
}
