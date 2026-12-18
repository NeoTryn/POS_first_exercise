package at.spengergasse.first_exercise_eidler.presentation.api;

import at.spengergasse.first_exercise_eidler.dtos.StudentDto;
import at.spengergasse.first_exercise_eidler.services.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class StudentRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    @Test
    void get_students_with_empty_list_returns_correctly_no_content() throws Exception {
        when(studentService.getStudents()).thenReturn(List.of());
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isNoContent())
                .andDo(print());
    }

    @Test
    void get_studentsref_with_empty_list_returns_correctly_no_content() throws Exception {
        when(studentService.getStudentsByRef("none")).thenReturn(List.of());
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isNoContent())
                .andDo(print());
    }

    @Test
    void get_students_with_populated_list_returns_correctly_ok() throws Exception {

        var dto = StudentDto.builder().studentRef("GUNDI").build();

        when(studentService.getStudents()).thenReturn(List.of(dto));
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andDo(print());
    }

    @Test
    void get_studentsref_with_populated_list_returns_correctly_ok() throws Exception {

        var dto = StudentDto.builder().studentRef("GUNDI").build();

        when(studentService.getStudentsByRef("GUNDI")).thenReturn(List.of(dto));
        mockMvc.perform(get("/api/students/GUNDI"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andDo(print());
    }
}
