package com.example.exercise_controlleradvise.Repository;

import com.example.exercise_controlleradvise.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParentRepository extends JpaRepository<Parent,Integer> {

    Parent getParentById(Integer id);
}
