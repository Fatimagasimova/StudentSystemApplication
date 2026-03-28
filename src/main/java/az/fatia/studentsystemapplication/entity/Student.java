package az.fatia.studentsystemapplication.entity;

import az.fatia.studentsystemapplication.enums.Status;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double grade;
    private String pin;
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status =  Status.ACTIVE;
}
