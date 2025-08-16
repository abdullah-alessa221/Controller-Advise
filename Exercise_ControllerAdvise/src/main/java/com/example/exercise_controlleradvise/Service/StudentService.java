package com.example.exercise_controlleradvise.Service;

import com.example.exercise_controlleradvise.Api.*;
import com.example.exercise_controlleradvise.Model.*;
import com.example.exercise_controlleradvise.Repository.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final SchoolRepository schoolRepository;
    private final SubscriptionRepository subscriptionRepository;

    public void addStudent(Student student){
        if(!schoolRepository.existsById(student.getSchoolId())){
            throw new ApiException("School id not found!");
        }


        studentRepository.save(student);

    }

    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    public void updateStudent(Integer id,Student student){
        Student oldStudent = studentRepository.getStudentById(id);

        if (oldStudent == null) {
            throw new ApiException("Not found");
        }

        oldStudent.setName(student.getName());
        oldStudent.setLevel(student.getLevel());
        oldStudent.setSchoolId(student.getSchoolId());

        studentRepository.save(oldStudent);
    }

    public void deleteStudent(Integer id){
        Student student = studentRepository.getStudentById(id);

        if (student == null) {
            throw new ApiException("Not Found");
        }

        studentRepository.delete(student);
    }






    //================================================ Extra Endpoints ==============================================================

    public Subscription getSubscriptionByStudentId(Integer id){
        Subscription studentSubscription = subscriptionRepository.getSubscriptionByStudentId(id);

        if (studentSubscription == null) {
            throw new ApiException("There is no subscription");
        }

        return studentSubscription;
    }
}
