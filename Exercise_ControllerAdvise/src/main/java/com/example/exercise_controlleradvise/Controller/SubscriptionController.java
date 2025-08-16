package com.example.exercise_controlleradvise.Controller;

import com.example.exercise_controlleradvise.Api.*;
import com.example.exercise_controlleradvise.Model.*;
import com.example.exercise_controlleradvise.Service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/subscription")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllSubscriptions(){
        return ResponseEntity.status(200).body((subscriptionService.getAllSubscriptions()));
    }


    //======================================== Extra Endpoints ================================================
    //4
    @PostMapping("/add")
    public ResponseEntity<?> newSubscription(@Valid @RequestBody Subscription subscription){

        subscriptionService.newSubscription(subscription);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    //5
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSubscription(@PathVariable Integer id,@Valid @RequestBody Subscription subscription){

        subscriptionService.updateSubscription(id,subscription);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));
    }

    //6
    @DeleteMapping("/cancel/{id}")
    public ResponseEntity<?> cancelSubscription(@PathVariable Integer id) {
        subscriptionService.cancelSubscription(id);
        return ResponseEntity.status(200).body(new ApiResponse("Subscription cancelled successfully"));
    }

    //7
    @PutMapping("/pause/{id}")
    public ResponseEntity<?> pauseSubscription(@PathVariable Integer id) {
        subscriptionService.pauseSubscription(id);
        return ResponseEntity.status(200).body(new ApiResponse("Subscription paused successfully"));
    }

    //8
    @PutMapping("/activate/{id}")
    public ResponseEntity<?> activateSubscription(@PathVariable Integer id) {
        subscriptionService.activateSubscription(id);
        return ResponseEntity.status(200).body(new ApiResponse("Subscription activated successfully"));
    }
    //9
    @PostMapping("/schedule/{subscriptionId}")
    public ResponseEntity<?> addSchedule(@PathVariable Integer subscriptionId, @RequestBody List<MealSchedule> scheduleList) {
        subscriptionService.addMealScheduleToSubscription(subscriptionId, scheduleList);
        return ResponseEntity.ok("Schedule added successfully");
    }

    @GetMapping("/subscriptions/meal-schedule/{subscriptionId}")
    public ResponseEntity<List<MealSchedule>> getMealSchedule(@PathVariable Integer subscriptionId) {
        List<MealSchedule> scheduleList = subscriptionService.getMealScheduleBySubscriptionId(subscriptionId);
        return ResponseEntity.ok(scheduleList);
    }

    @GetMapping("/subscribers/count/{cafeteriaId}")
    public ResponseEntity<Integer> getSubscribersCount(@PathVariable Integer cafeteriaId) {
        int count = subscriptionService.getNumberOfStudentsSubscribedToCafeteria(cafeteriaId);
        return ResponseEntity.ok(count);
    }

}
