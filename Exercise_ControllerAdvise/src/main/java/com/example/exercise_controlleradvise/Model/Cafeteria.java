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
public class Cafeteria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Cafeteria name is required")
    @Size(min = 1, max = 100, message = "Cafeteria name should be between 1 and 100 characters")
    @Column(columnDefinition = "varchar(100) not null")
    private String name;

    @NotNull(message = "School id is required")
    @Positive(message = "School is should be greater than 0")
    @Column(columnDefinition = "int not null unique")
    private Integer schoolId;
}
