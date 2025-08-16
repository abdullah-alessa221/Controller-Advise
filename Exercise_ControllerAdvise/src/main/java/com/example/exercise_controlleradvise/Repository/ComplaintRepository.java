package com.example.exercise_controlleradvise.Repository;

import com.example.exercise_controlleradvise.Model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Integer> {

    List<Complaint> findByParentId(Integer parentId);

    List<Complaint> findBySchoolId(Integer schoolId);

    List<Complaint> findByCafeteriaId(Integer cafeteriaId);

    Integer countByCafeteriaId(Integer id);
}
