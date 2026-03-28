package az.fatia.studentsystemapplication.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentRequestDto {

    private String name;
    private Double grade;
    private String pin;
    private String email;
}
