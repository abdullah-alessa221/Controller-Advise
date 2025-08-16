package com.example.exercise_controlleradvise.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Parent ID is required")
    @Column(nullable = false)
    private Integer parentId;

    @NotNull(message = "School ID is required")
    @Column(nullable = false)
    private Integer schoolId;

    @NotNull(message = "Cafeteria ID is required")
    @Column(nullable = false)
    private Integer cafeteriaId;

    @NotNull(message = "Subject is required")
    @Size(min = 3, max = 255, message = "Subject must be between 3 and 255 characters")
    @Column(nullable = false, length = 255)
    private String subject;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
