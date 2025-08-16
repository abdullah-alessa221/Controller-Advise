package com.example.exercise_controlleradvise.Service;

import com.example.exercise_controlleradvise.Api.*;
import com.example.exercise_controlleradvise.Model.*;
import com.example.exercise_controlleradvise.Repository.*;;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public void submitComplaint(Complaint complaint) {
        complaint.setCreatedAt(LocalDateTime.now());
        complaintRepository.save(complaint);
    }

    public List<Complaint> getComplaintsByParent(Integer parentId) {
        return complaintRepository.findByParentId(parentId);
    }

    public List<Complaint> getComplaintsBySchool(Integer schoolId) {
        return complaintRepository.findBySchoolId(schoolId);
    }


    public Integer countComplaintsByCafeteria(Integer cafeteriaId) {
        return complaintRepository.countByCafeteriaId(cafeteriaId);
    }
}
