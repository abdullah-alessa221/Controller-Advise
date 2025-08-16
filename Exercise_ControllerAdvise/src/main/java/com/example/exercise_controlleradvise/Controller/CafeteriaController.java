package com.example.exercise_controlleradvise.Controller;

import com.example.exercise_controlleradvise.Api.ApiResponse;
import com.example.exercise_controlleradvise.Model.*;
import com.example.exercise_controlleradvise.Service.CafeteriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cafeteria")
@RequiredArgsConstructor
public class CafeteriaController {

    private final CafeteriaService cafeteriaService;

    @PostMapping("/add")
    public ResponseEntity<?> addCafeteria(@Valid @RequestBody Cafeteria cafeteria){

        cafeteriaService.addCafeteria(cafeteria);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllCafeteria(){
        return ResponseEntity.status(200).body((cafeteriaService.getAllCafeteria()));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCafeteria(@PathVariable Integer id,@Valid @RequestBody Cafeteria cafeteria){

        cafeteriaService.updateCafeteria(id,cafeteria);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCafeteria(@PathVariable Integer id){
        cafeteriaService.deleteCafeteria(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
    }











    //============================================ Extra Endpoints ==================================================
    // 10
    @GetMapping("/get-menu/{id}")
    public ResponseEntity<?> getMenu(@PathVariable Integer id){
        return ResponseEntity.status(200).body(cafeteriaService.getMenu(id));
    }


    //11
    @GetMapping("/search-by-name/{name}")
    public ResponseEntity<?> searchMealsByMealName(@PathVariable String name){
        return ResponseEntity.status(200).body(cafeteriaService.searchMealsByMealName(name));
    }


    //12
    @GetMapping("/search-by-ingredient/{ingredient}")
    public ResponseEntity<?> searchMealByIngredient(@PathVariable String ingredient){
        return ResponseEntity.status(200).body(cafeteriaService.searchMealByIngredient(ingredient));
    }


}
