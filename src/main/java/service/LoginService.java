package service;

import at.favre.lib.crypto.bcrypt.BCrypt;
import domain.Student;
import dto.LoginRequest;
import dto.Response;
import lombok.RequiredArgsConstructor;
import mapper.StudentMapper;
import repository.StudentRepository;

import java.util.Optional;

@RequiredArgsConstructor
public class LoginService {

    private final StudentRepository studentRepository;

    public Response authenticate(LoginRequest loginRequest) {
        Optional<Student> studentOptional = studentRepository.findByNumber(loginRequest.getNumber());
        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();
            if (BCrypt.verifyer().verify(loginRequest.getPassword().toCharArray(), student.getPassword()).verified) {
                return new Response(false, null, StudentMapper.INSTANCE.toStudentDTO(student));
            }
        }
        return new Response(true, "Invalid Credentials", null);
    }
}
