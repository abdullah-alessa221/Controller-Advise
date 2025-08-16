package com.example.exercise_controlleradvise.Controller;

import com.example.exercise_controlleradvise.Api.*;
import com.example.exercise_controlleradvise.Model.*;
import com.example.exercise_controlleradvise.Service.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/complaints")
@AllArgsConstructor
public class ComplaintController {

    private final ComplaintService complaintService;

    @PostMapping("/submit")
    public ResponseEntity<?> submitComplaint(@Valid @RequestBody Complaint complaint) {
        complaintService.submitComplaint(complaint);
        return ResponseEntity.status(200).body(new ApiResponse("Submitted Successfully"));
    }

    @GetMapping("/parent/{parentId}")
    public ResponseEntity<?> getComplaintsByParent(@PathVariable Integer parentId) {
       return ResponseEntity.status(200).body(complaintService.getComplaintsByParent(parentId));
    }

    @GetMapping("/school/{schoolId}")
    public ResponseEntity<?> getComplaintsBySchool(@PathVariable Integer schoolId) {
        return ResponseEntity.status(200).body(complaintService.getComplaintsBySchool(schoolId));
    }

    @GetMapping("/cafeteria/{cafeteriaId}")
    public ResponseEntity<?> getComplaintsByCafeteria(@PathVariable Integer cafeteriaId) {
        return ResponseEntity.status(200).body(cafeteriaId);
    }



    @GetMapping("/count/by-cafeteria/{cafeteriaId}")
    public ResponseEntity<Integer> getComplaintCountByCafeteria(@PathVariable Integer cafeteriaId) {
        int count = complaintService.countComplaintsByCafeteria(cafeteriaId);
        return ResponseEntity.ok(count);
    }

}
