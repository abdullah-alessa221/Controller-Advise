package com.example.exercise_controlleradvise.Repository;

import com.example.exercise_controlleradvise.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MealScheduleRepository extends JpaRepository<MealSchedule, Integer> {
    List<MealSchedule> findBySubscriptionId(Integer subscriptionId);
}
