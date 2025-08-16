package com.example.exercise_controlleradvise.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Parent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty(message = "Parent name is required")
    @Size(min = 2,max = 100, message = "Parent name should between 2 and 100")
    @Column(columnDefinition = "varchar(100) not null")
    private String name;

    @NotEmpty(message = "Parent email is required")
    @Size(min = 2,max = 100, message = "Parent email should between 2 and 100")
    @Column(columnDefinition = "varchar(100) not null")
    private String email;


    @NotNull(message = "Balance is required")
    @Column(columnDefinition = "double not null")
    private Double balance;
}
