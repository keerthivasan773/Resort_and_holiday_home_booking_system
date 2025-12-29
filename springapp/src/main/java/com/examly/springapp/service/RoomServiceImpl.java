package com.examly.springapp.service;
import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class RoomServiceImpl implements RoomService {
    
    private final RoomRepo roomRepo;
    
    public RoomServiceImpl(RoomRepo roomRepo) {
        this.roomRepo = roomRepo;
    }
    
    @Override
    public Room create(Room room){
        return roomRepo.save(room);
    }

    @Override
    public List<Room> getAll(){
        return roomRepo.findAll();
    }

    @Override
    public Room getById(Long id){
        return roomRepo.findById(id).orElse(null);
    }

    @Override
    public Room update(Long id, Room room){
        room.setRoomId(id);
        return roomRepo.save(room);
    }
    
    @Override
    public List<Room> getRoomsByCategoryName(String categoryName) {
        return roomRepo.findByRoomCategoryCategoryName(categoryName);
    }
    
    @Override
    public List<Room> getRoomsByNumber(String roomNumber) {
        return roomRepo.findByRoomNumber(roomNumber);
    }
}
