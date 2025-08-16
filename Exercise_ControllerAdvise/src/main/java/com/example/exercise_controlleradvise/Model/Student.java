package com.example.exercise_controlleradvise.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Student name is required")
    @Size(min = 2, max = 200, message = "Student name should be between 2 nad 200 characters")
    @Column(columnDefinition = "varchar(200) not null")
    private String name;

    @NotEmpty(message = "Level is required")
    @Size(min = 2, max = 30, message = "Student level should be between 2 and 30 charters")
    @Column(columnDefinition = "varchar(30) not null")
    private String level;

    @NotNull(message = "School id is required")
    @Positive(message = "School id should be greater than 0")
    @Column(columnDefinition = "int not null ")
    private Integer schoolId;


    @NotNull(message = "Parent is is required")
    @Positive(message = "Parent id should be greater than 0")
    @Column(columnDefinition = "int not null")
    private Integer parentId;






}
