package com.example.exercise_controlleradvise.Service;

import com.example.exercise_controlleradvise.Model.*;
import com.example.exercise_controlleradvise.Repository.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.exercise_controlleradvise.Api.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;


@Service
@AllArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final ParentRepository parentRepository;
    private final MealRepository mealRepository;
    private final StudentRepository studentRepository;
    private final CafeteriaRepository cafeteriaRepository;
    private final MealScheduleRepository mealScheduleRepository;



    public List<Subscription> getAllSubscriptions() {
        return subscriptionRepository.findAll();
    }



    //==================================================== Extra Endpoint ============================

    public void newSubscription(Subscription subscription) {


        Parent parent = parentRepository.findById(subscription.getParentId())
                .orElseThrow(() -> new ApiException("Parent not found"));


        Student student = studentRepository.findById(subscription.getStudentId())
                .orElseThrow(() -> new ApiException("Student not found"));

        if (!student.getParentId().equals(parent.getId())) {
            throw new ApiException("This student does not belong to the specified parent");
        }


        Meal meal = mealRepository.findById(subscription.getMealId())
                .orElseThrow(() -> new ApiException("Meal Not Found"));


        Cafeteria cafeteria = cafeteriaRepository.findById(meal.getCafeteriaId())
                .orElseThrow(() -> new ApiException("Cafeteria not found"));


        if (!student.getSchoolId().equals(cafeteria.getSchoolId())) {
            throw new ApiException("Student and cafeteria must belong to the same school");
        }


        switch (subscription.getType().toUpperCase()) {
            case "DAILY" -> {
                subscription.setEndDate(LocalDate.now().plusDays(1));
                subscription.setSubscriptionPrice(meal.getPrice());
            }
            case "WEEKLY" -> {
                subscription.setEndDate(LocalDate.now().plusWeeks(1));
                subscription.setSubscriptionPrice(meal.getPrice() * 7);
            }
            case "MONTHLY" -> {
                subscription.setEndDate(LocalDate.now().plusMonths(1));
                subscription.setSubscriptionPrice(meal.getPrice() * 30);
            }
            default -> throw new ApiException("Invalid subscription type");
        }


        if (parent.getBalance() < subscription.getSubscriptionPrice()) {
            throw new ApiException("Insufficient balance");
        }


        parent.setBalance(parent.getBalance() - subscription.getSubscriptionPrice());
        parentRepository.save(parent);

        subscription.setStartDate(LocalDate.now());
        subscription.setStatus("ACTIVE");

        subscriptionRepository.save(subscription);
    }


    public void updateSubscription(Integer id, Subscription subscription) {
        Subscription oldSub = subscriptionRepository.getSubscriptionById(id);

        if (oldSub == null) {
            throw new ApiException("Subscription not found");
        }

        if (!oldSub.getStatus().equalsIgnoreCase("ACTIVE")) {
            throw new ApiException("Cannot update subscription that is not active");
        }

        if (!oldSub.getMealId().equals(subscription.getMealId())) {
            Meal newMeal = mealRepository.getMealsById(subscription.getMealId());

            if (newMeal == null) {
                throw new ApiException("New meal not found");
            }

            LocalDate today = LocalDate.now();
            long daysRemaining = ChronoUnit.DAYS.between(today, oldSub.getEndDate());
            if (daysRemaining < 0) {
                throw new ApiException("Subscription already ended");
            }

            long totalDays = ChronoUnit.DAYS.between(oldSub.getStartDate(), oldSub.getEndDate());

            if (totalDays <= 0) {
                throw new ApiException("Invalid subscription dates");
            }

            double oldDailyPrice = oldSub.getSubscriptionPrice() / (double) totalDays;
            double newDailyPrice = newMeal.getPrice();

            double oldRemainingValue = oldDailyPrice * daysRemaining;
            double newRemainingValue = newDailyPrice * daysRemaining;

            Parent parent = parentRepository.getParentById(oldSub.getParentId());
            if (parent == null) {
                throw new ApiException("Parent not found");
            }

            double difference = newRemainingValue - oldRemainingValue;

            if (difference > 0) {
                if (parent.getBalance() < difference) {
                    throw new ApiException("Insufficient balance to upgrade meal");
                }
                parent.setBalance(parent.getBalance() - difference);
            } else if (difference < 0) {
                parent.setBalance(parent.getBalance() + (-difference));
            }
            parentRepository.save(parent);

            oldSub.setMealId(subscription.getMealId());
            oldSub.setSubscriptionPrice(newDailyPrice * totalDays);

            subscriptionRepository.save(oldSub);

        } else {
            throw new ApiException("Meal is the same, no update required");
        }
    }



    public void cancelSubscription(Integer subscriptionId) {
        Subscription subscription = subscriptionRepository.getSubscriptionById(subscriptionId);
        if (subscription == null) {
            throw new ApiException("Subscription not found");
        }
        if (!subscription.getStatus().equalsIgnoreCase("ACTIVE")) {
            throw new ApiException("Subscription is not active");
        }

        Parent parent = parentRepository.getParentById(subscription.getParentId());
        if (parent == null) {
            throw new ApiException("Parent not found");
        }

        LocalDate today = LocalDate.now();
        LocalDate endDate = subscription.getEndDate();

        if (endDate.isAfter(today)) {
            long daysRemaining = ChronoUnit.DAYS.between(today, endDate);
            long totalDays = ChronoUnit.DAYS.between(subscription.getStartDate(), endDate);

            double dailyPrice = subscription.getSubscriptionPrice() / (double) totalDays;
            double refundAmount = dailyPrice * daysRemaining;

            parent.setBalance(parent.getBalance() + refundAmount);
            parentRepository.save(parent);
        }

        subscription.setStatus("CANCELLED");
        subscriptionRepository.save(subscription);
    }




    public void pauseSubscription(Integer subscriptionId) {
        Subscription subscription = subscriptionRepository.getSubscriptionById(subscriptionId);
        if (subscription == null) {
            throw new ApiException("Subscription not found");
        }
        if (!subscription.getStatus().equalsIgnoreCase("ACTIVE")) {
            throw new ApiException("Subscription is not active");
        }

        subscription.setStatus("PAUSED");
        subscription.setPauseDate(LocalDate.now());
        subscriptionRepository.save(subscription);
    }


    public void activateSubscription(Integer subscriptionId) {
        Subscription subscription = subscriptionRepository.getSubscriptionById(subscriptionId);
        if (subscription == null) {
            throw new ApiException("Subscription not found");
        }
        if (!subscription.getStatus().equalsIgnoreCase("PAUSED")) {
            throw new ApiException("Subscription is not paused");
        }

        Parent parent = parentRepository.getParentById(subscription.getParentId());
        if (parent == null) {
            throw new ApiException("Parent not found");
        }

        LocalDate pauseDate = subscription.getPauseDate();
        LocalDate today = LocalDate.now();

        long pausedDays = java.time.temporal.ChronoUnit.DAYS.between(pauseDate, today);


        subscription.setEndDate(subscription.getEndDate().plusDays(pausedDays));
        subscription.setStatus("ACTIVE");
        subscription.setPauseDate(null);

        subscriptionRepository.save(subscription);
    }



    public void addMealScheduleToSubscription(Integer subscriptionId, List<MealSchedule> scheduleList) {
        Subscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new ApiException("Subscription not found"));

        if (!"ACTIVE".equalsIgnoreCase(subscription.getStatus())) {
            throw new ApiException("Can only add schedule to active subscriptions");
        }

        Student student = studentRepository.findById(subscription.getStudentId())
                .orElseThrow(() -> new ApiException("Student not found"));

        Parent parent = parentRepository.findById(subscription.getParentId())
                .orElseThrow(() -> new ApiException("Parent not found"));

        Meal oldMeal = mealRepository.findById(subscription.getMealId())
                .orElseThrow(() -> new ApiException("Old meal not found"));

        double oldMealPrice = oldMeal.getPrice();


        double totalOldCost = oldMealPrice * scheduleList.size();
        double totalNewCost = 0.0;


        for (MealSchedule schedule : scheduleList) {
            Meal newMeal = mealRepository.findById(schedule.getMealId())
                    .orElseThrow(() -> new ApiException("Meal not found"));

            Cafeteria cafeteria = cafeteriaRepository.findById(newMeal.getCafeteriaId())
                    .orElseThrow(() -> new ApiException("Cafeteria not found"));

            if (!student.getSchoolId().equals(cafeteria.getSchoolId())) {
                throw new ApiException("Meal's cafeteria must be in the same school as the student");
            }

            totalNewCost += newMeal.getPrice();
        }


        double difference = totalNewCost - totalOldCost;

        if (difference > 0) {

            if (parent.getBalance() < difference) {
                throw new ApiException("Insufficient balance for parent to cover the difference");
            }
            parent.setBalance(parent.getBalance() - difference);
        } else if (difference < 0) {

            parent.setBalance(parent.getBalance() + Math.abs(difference));
        }


        parentRepository.save(parent);

        subscription.setSubscriptionPrice(totalNewCost);
        subscriptionRepository.save(subscription);

        for (MealSchedule schedule : scheduleList) {
            schedule.setSubscriptionId(subscriptionId);
            mealScheduleRepository.save(schedule);
        }
    }



    public List<MealSchedule> getMealScheduleBySubscriptionId(Integer subscriptionId) {

        List<MealSchedule> scheduleList = mealScheduleRepository.findBySubscriptionId(subscriptionId);

        if (scheduleList.isEmpty()) {
            throw new ApiException("No meal schedule found for subscription id: " + subscriptionId);
        }

        return scheduleList;
    }

    public Integer getNumberOfStudentsSubscribedToCafeteria(Integer cafeteriaId) {
        List<Subscription> subscriptions = subscriptionRepository.findAll();

        int count = 0;

        for (Subscription sub : subscriptions) {
            if (!"ACTIVE".equalsIgnoreCase(sub.getStatus())) {
                continue;
            }

            Meal meal = mealRepository.findById(sub.getMealId())
                    .orElseThrow(() -> new ApiException("Meal not found for subscription id: " + sub.getId()));

            if (meal.getCafeteriaId().equals(cafeteriaId)) {
                count++;
            }
        }

        return count;
    }

}
