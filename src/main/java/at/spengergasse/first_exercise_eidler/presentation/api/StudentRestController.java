package at.spengergasse.first_exercise_eidler.presentation.api;

import at.spengergasse.first_exercise_eidler.commands.CreateStudentCommand;
import at.spengergasse.first_exercise_eidler.dtos.StudentDto;
import at.spengergasse.first_exercise_eidler.services.StudentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor

@RestController
@RequestMapping("/api/students")
public class StudentRestController {

    private final StudentService studentService;

    @GetMapping()
    public ResponseEntity<List<StudentDto>> getStudents() {
        var students = studentService.getStudents();

        return (students.isEmpty())
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(students);
    }

    @GetMapping("/{ref}")
    public ResponseEntity<List<StudentDto>> getStudentsByRef(@PathVariable String ref) {
        var students = studentService.getStudentsByRef(ref);

        return (students.isEmpty())
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(students);
    }

    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@Valid @RequestBody CreateStudentCommand cmd) throws URISyntaxException {
        return ResponseEntity.created(new URI("")).body(studentService.create(cmd));
    }
}
