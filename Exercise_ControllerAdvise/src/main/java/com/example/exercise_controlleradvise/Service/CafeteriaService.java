package com.example.exercise_controlleradvise.Service;


import com.example.exercise_controlleradvise.Model.*;
import com.example.exercise_controlleradvise.Repository.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.exercise_controlleradvise.Api.*;

import java.util.List;

@Service
@AllArgsConstructor
public class CafeteriaService {

    private final CafeteriaRepository cafeteriaRepository;
    private final SchoolRepository schoolRepository;
    private final MealRepository mealRepository;

    public void addCafeteria(Cafeteria cafeteria){
        if(!schoolRepository.existsById(cafeteria.getSchoolId())){
            throw new ApiException(" Not found!");
        }

        cafeteriaRepository.save(cafeteria);

    }

    public List<Cafeteria> getAllCafeteria(){
        return cafeteriaRepository.findAll();
    }

    public void updateCafeteria(Integer id,Cafeteria cafeteria){
        Cafeteria oldCafeteria = cafeteriaRepository.getCafeteriaById(id);

        if (oldCafeteria == null) {
            throw new ApiException("Not found");
        }

        oldCafeteria.setName(cafeteria.getName());
        oldCafeteria.setSchoolId(cafeteria.getSchoolId());

        cafeteriaRepository.save(oldCafeteria);
    }

    public void deleteCafeteria(Integer id){
        Cafeteria cafeteria = cafeteriaRepository.getCafeteriaById(id);

        if (cafeteria == null) {
            throw new ApiException("Not Found");
        }

        cafeteriaRepository.delete(cafeteria);
    }








//=========================================== Extra Endpoints =====================================================
    public List<Meal> getMenu(Integer id){
            List<Meal> meals = mealRepository.findByCafeteriaId(id);
            if(meals.isEmpty()){
                throw new ApiException("Sorry there is no meals now");
            }
            return meals;
    }

    public List<Meal> searchMealsByMealName(String name){
        List<Meal> meals = mealRepository.searchMealByMealName(name);

        if (meals.isEmpty()) {
            throw new ApiException("Sorry, we do not have this meal");
        }
        return meals;
    }

    public List<Meal> searchMealByIngredient(String ingredient){
        List<Meal> meals = mealRepository.searchMealByIngredient(ingredient);

        if(meals.isEmpty()){
            throw new ApiException("Sorry, we do not have this meal");
        }

        return meals;
    }
}
