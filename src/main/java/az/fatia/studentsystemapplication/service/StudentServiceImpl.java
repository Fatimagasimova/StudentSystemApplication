package az.fatia.studentsystemapplication.service;

import az.fatia.studentsystemapplication.dto.request.StudentRequestDto;
import az.fatia.studentsystemapplication.dto.response.StudentResponseDto;
import az.fatia.studentsystemapplication.entity.Student;
import az.fatia.studentsystemapplication.enums.Status;
import az.fatia.studentsystemapplication.repository.StudentRepository;
import az.fatia.studentsystemapplication.service.impl.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;


    @Override
    public void createStudent(StudentRequestDto requestDto) {
        Student student = new Student();
        student.setName(requestDto.getName());
        student.setEmail(requestDto.getEmail());
        student.setGrade(requestDto.getGrade());
        student.setPin(requestDto.getPin());
        student.setStatus(Status.ACTIVE);
        studentRepository.save(student);
    }

    @Override
    public StudentResponseDto getStudentById(Long id) {
        Student studentById = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student with id " + id + " not found"));
        return mapToResponseDto(studentById);
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        List<Student> studentList = studentRepository.findAll().stream()
                .filter(s -> s.getStatus() == Status.ACTIVE)
                .toList();
        List<StudentResponseDto> studentResponseDtoList = new ArrayList<>();
        studentList.forEach(student -> {
            studentResponseDtoList.add(mapToResponseDto(student));
        });
        return studentResponseDtoList;
    }

    @Override
    public StudentResponseDto updateStudent(Long id, StudentRequestDto requestDto) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student with id " + id + " not found"));
        student.setName(requestDto.getName());
        student.setEmail(requestDto.getEmail());
        student.setGrade(requestDto.getGrade());
        student.setPin(requestDto.getPin());
        studentRepository.save(student);

        return mapToResponseDto(student);
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student with id " + id + " not found"));
        student.setStatus(Status.INACTIVE);
        studentRepository.save(student);
    }

    private StudentResponseDto mapToResponseDto(Student student) {
        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setName(student.getName());
        studentResponseDto.setGrade(student.getGrade());
        return studentResponseDto;
    }
}
