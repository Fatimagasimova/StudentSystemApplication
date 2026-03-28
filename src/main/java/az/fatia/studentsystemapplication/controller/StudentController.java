package az.fatia.studentsystemapplication.controller;


import az.fatia.studentsystemapplication.dto.request.StudentRequestDto;
import az.fatia.studentsystemapplication.dto.response.StudentResponseDto;
import az.fatia.studentsystemapplication.service.impl.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/create")
    public void createStudent(@RequestBody StudentRequestDto requestDto){
        studentService.createStudent(requestDto);
    }

    @GetMapping("/{id}")
    public StudentResponseDto getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }

    @GetMapping
    public List<StudentResponseDto> getAllStudents(){
        return studentService.getAllStudents();
    }

    @PutMapping("/update/{id}")
    public StudentResponseDto updateStudent(@PathVariable Long id, @RequestBody StudentRequestDto requestDto){
        return studentService.updateStudent(id,requestDto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
    }
}
