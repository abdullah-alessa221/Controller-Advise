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
@RequestMapping("/api/v1/meal")
@RequiredArgsConstructor
public class MealController {

    private final MealService mealService;

    @PostMapping("/add")
    public ResponseEntity<?> addMeal(@Valid @RequestBody Meal meal){

        mealService.addMeal(meal);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllMeal(){
        return ResponseEntity.status(200).body((mealService.getAllMeal()));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMeal(@PathVariable Integer id,@Valid @RequestBody Meal meal){

        mealService.updateMeal(id,meal);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMeal(@PathVariable Integer id){
        mealService.deleteMeal(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
    }
}
