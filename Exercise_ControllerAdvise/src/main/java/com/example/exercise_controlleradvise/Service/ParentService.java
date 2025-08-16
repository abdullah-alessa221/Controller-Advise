package com.example.exercise_controlleradvise.Service;

import com.example.exercise_controlleradvise.Api.*;
import com.example.exercise_controlleradvise.Model.*;
import com.example.exercise_controlleradvise.Repository.*;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ParentService {

    private final ParentRepository parentRepository;

    public void addParent(Parent parent){


        parentRepository.save(parent);

    }

    public List<Parent> getAllParent(){
        return parentRepository.findAll();
    }

    public void updateParent(Integer id,Parent parent){
        Parent oldParent = parentRepository.getParentById(id);

        if (oldParent == null) {
            throw new ApiException("Not found");
        }

        oldParent.setName(parent.getName());
        oldParent.setEmail(parent.getEmail());
        oldParent.setBalance(parent.getBalance());


        parentRepository.save(oldParent);
    }

    public void deleteParent(Integer id){
        Parent parent = parentRepository.getParentById(id);

        if (parent == null) {
            throw new ApiException("Not Found");
        }

        parentRepository.delete(parent);
    }








//======================================================================== Extra Endpoints =====================================================================

    public void addBalance(Integer parentId, Double balance){
        Parent parent = parentRepository.getParentById(parentId);

        if (parent == null) {
            throw new ApiException("Parent Not Found");
        }

        parent.setBalance(parent.getBalance()+balance);
        parentRepository.save(parent);
    }





}
