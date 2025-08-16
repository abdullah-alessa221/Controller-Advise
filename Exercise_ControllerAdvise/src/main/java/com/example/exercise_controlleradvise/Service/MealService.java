package com.example.exercise_controlleradvise.Service;

import com.example.exercise_controlleradvise.Api.*;
import com.example.exercise_controlleradvise.Model.*;
import com.example.exercise_controlleradvise.Repository.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class MealService {

    private final CafeteriaRepository cafeteriaRepository;
    private final MealRepository mealRepository;

    public void addMeal(Meal meal){
        if(!cafeteriaRepository.existsById(meal.getCafeteriaId())){
            throw new ApiException(" Not found!");
        }

        mealRepository.save(meal);

    }

    public List<Meal> getAllMeal(){
        return mealRepository.findAll();
    }

    public void updateMeal(Integer id,Meal meal){
        Meal oldMeal = mealRepository.getMealsById(id);

        if (oldMeal == null) {
            throw new ApiException("Not found");
        }

        oldMeal.setName(meal.getName());
        oldMeal.setPrice(meal.getPrice());
        oldMeal.setIngredient(meal.getIngredient());
        oldMeal.setAvailability(meal.getAvailability());
        oldMeal.setCafeteriaId(meal.getCafeteriaId());

        mealRepository.save(oldMeal);
    }

    public void deleteMeal(Integer id){
        Meal meal = mealRepository.getMealsById(id);

        if (meal == null) {
            throw new ApiException("Not Found");
        }

        mealRepository.delete(meal);
    }
}
