package service;

import config.AppConfig;
import domain.Student;
import dto.LoginRequest;
import dto.Response;
import mapper.StudentMapper;
import repository.StudentsDAO;

import java.sql.SQLException;
import java.util.Optional;

public class LoginService {

    private final StudentsDAO studentsDAO;

    public LoginService() throws SQLException {
        this.studentsDAO = new StudentsDAO(AppConfig.getMySqlDataSource());
    }

    public Response authenticate(LoginRequest loginRequest) {
        Optional<Student> studentOptional = studentsDAO.findById(loginRequest.getId());
        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();
            if (loginRequest.getPassword().equalsIgnoreCase(student.getPassword())) {
                return new Response(false, null, StudentMapper.toStudentDTO(student));
            }
        }
        return new Response(true, "Invalid Credentials", null);
    }
}

//return BCrypt.verifyer().verify(receivedPassword.toCharArray(), password).verified;

