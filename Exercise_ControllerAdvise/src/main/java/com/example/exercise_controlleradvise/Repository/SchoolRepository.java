package com.example.exercise_controlleradvise.Repository;


import com.example.exercise_controlleradvise.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SchoolRepository extends JpaRepository<School,Integer> {

    School getSchoolById(Integer id);





}
