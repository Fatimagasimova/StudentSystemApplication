package az.fatia.studentsystemapplication.service.impl;

import az.fatia.studentsystemapplication.dto.request.StudentRequestDto;
import az.fatia.studentsystemapplication.dto.response.StudentResponseDto;

import java.util.List;

public interface StudentService {

    public void createStudent(StudentRequestDto requestDto);

    public StudentResponseDto getStudentById(Long id);

    public List<StudentResponseDto> getAllStudents();

    public StudentResponseDto updateStudent(Long id, StudentRequestDto requestDto);

    public void deleteStudent(Long id);
}
