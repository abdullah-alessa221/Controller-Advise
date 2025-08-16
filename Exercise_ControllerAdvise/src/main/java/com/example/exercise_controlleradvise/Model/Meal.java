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
public class Meal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Meal name is required")
    @Size(min = 1, max = 20, message = "Meal name should be between 1 and 20")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;

    @NotNull(message = "Meal price is required")
    @Positive(message = "Meal price should be greater than 0")
    @Column(columnDefinition = "double not null")
    private Double price;

    @NotEmpty(message = "Meal ingredient is required")
    @Size(min = 1, max = 1000, message = "Meal ingredient should be between 1 and 1000 characters")
    @Column(columnDefinition = "varchar(1000) not null")
    private String ingredient;

    @NotNull(message = "Meal availability is required")
    @Column(nullable = false)
    private Boolean availability;

    @NotNull(message = "Cafeteria id is required")
    @Positive(message = "Cafeteria id should be greater than 0")
    @Column(columnDefinition = "int not null ")
    private Integer cafeteriaId;


}
