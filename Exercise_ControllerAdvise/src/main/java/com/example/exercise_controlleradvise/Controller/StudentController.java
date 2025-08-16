package com.example.exercise_controlleradvise.Controller;

import com.example.exercise_controlleradvise.Api.*;
import com.example.exercise_controlleradvise.Model.*;
import com.example.exercise_controlleradvise.Service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@Valid @RequestBody Student student){

        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllStudent(){
        return ResponseEntity.status(200).body((studentService.getAllStudent()));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Integer id,@Valid @RequestBody Student student){

        studentService.updateStudent(id,student);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
    }






    //================================================================== Extra Endpoints ===========================================
    //3
    @GetMapping("/get-student-subscription/{id}")
    public ResponseEntity<?> getSubscriptionByStudentId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(studentService.getSubscriptionByStudentId(id));
    }
}
