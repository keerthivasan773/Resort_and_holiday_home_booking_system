package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService{
    
    private final RoomCategoryRepo repository;
    
    public RoomCategoryServiceImpl(RoomCategoryRepo repository) {
        this.repository = repository;
    }
    
    @Override
    public RoomCategory create(RoomCategory roomCategory){
        return repository.save(roomCategory);
    }

    @Override
    public List<RoomCategory> getAll(){
        return repository.findAll();
    }

    @Override
    public RoomCategory getById(Long id){
        return repository.findById(id).orElse(null);
    }

    @Override 
    public RoomCategory update(Long id, RoomCategory roomCategory){
        roomCategory.setCategoryId(id);
        return repository.save(roomCategory);
    }  
}
