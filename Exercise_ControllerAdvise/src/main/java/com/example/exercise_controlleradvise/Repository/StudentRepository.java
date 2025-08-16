package com.example.exercise_controlleradvise.Repository;

import com.example.exercise_controlleradvise.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {

    @Query("select s from Student s where s.id=?1 ")
    Student getStudentById(Integer id);

    @Query("select s from Student s where s.schoolId=?1 ")
    List<Student> getAllStudentsBySchoolId(Integer id);
}
