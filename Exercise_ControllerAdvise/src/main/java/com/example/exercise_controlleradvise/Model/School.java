package com.example.exercise_controlleradvise.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "School Name Is Required!")
    @Size(min = 1, max = 200, message = "School name should be between 1 and 200 characters")
    @Column(columnDefinition = "varchar(200) not null")
    private String name;

    @NotEmpty(message = "School location is required")
    @Size(min = 2, max = 200, message = "School location should be between 2 and 200 characters")
    @Column(columnDefinition = "varchar(200) not null")
    private String location;

}
