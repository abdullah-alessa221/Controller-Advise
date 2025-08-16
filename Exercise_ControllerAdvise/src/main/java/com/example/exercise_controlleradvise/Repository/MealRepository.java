package com.example.exercise_controlleradvise.Repository;

import com.example.exercise_controlleradvise.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MealRepository extends JpaRepository<Meal, Integer> {

    Meal getMealsById(Integer id);

    @Query("select m from Meal m where m.cafeteriaId=?1 ")
    List<Meal> findByCafeteriaId(Integer id);

    @Query("select m from Meal m where m.name=?1 ")
    List<Meal> searchMealByMealName(String name);

    @Query("select m from Meal m where m.ingredient=?1 ")
    List<Meal> searchMealByIngredient(String ingredient);
}
