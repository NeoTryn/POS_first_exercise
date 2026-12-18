package at.spengergasse.first_exercise_eidler.services;

import at.spengergasse.first_exercise_eidler.commands.CreateStudentCommand;
import at.spengergasse.first_exercise_eidler.dtos.StudentDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor

@Service
@Transactional(readOnly = true)
public class StudentService {

    public List<StudentDto> getStudents() {
        return null;
    }

    public List<StudentDto> getStudentsByRef(String studentRef) {
        return null;
    }

    @Transactional(readOnly = false)
    public StudentDto create(@NotNull @Valid CreateStudentCommand cmd) {
        return null;
    }
}
