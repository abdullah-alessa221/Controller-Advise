package com.example.exercise_controlleradvise.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Parent ID is required")
    @Column(nullable = false)
    private Integer parentId;

    @NotNull(message = "Student ID is required")
    @Column(nullable = false)
    private Integer studentId;

    @NotNull(message = "Meal ID is required")
    @Column(nullable = false)
    private Integer mealId;

    @NotNull(message = "Subscription type is required")
    @Pattern(regexp = "DAILY|WEEKLY|MONTHLY", message = "Type must be DAILY, WEEKLY, or MONTHLY")
    @Column(nullable = false)
    private String type;


    @Column(columnDefinition = "varchar(30)")
    private String status;


    @Column(columnDefinition = "double ")
    private Double subscriptionPrice; //total


    @Column(nullable = false)
    private LocalDate startDate=LocalDate.now();

    private LocalDate endDate;

    private LocalDate pauseDate;

}
