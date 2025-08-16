package com.example.exercise_controlleradvise.Repository;
import com.example.exercise_controlleradvise.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SubscriptionRepository extends JpaRepository<Subscription, Integer> {

    Subscription getSubscriptionById(Integer id);

    @Query("select s from Subscription s where s.studentId=?1 ")
    Subscription getSubscriptionByStudentId(Integer id);


}
