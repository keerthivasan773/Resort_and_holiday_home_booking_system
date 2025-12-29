package com.examly.springapp.service;

import com.examly.springapp.model.Room;
import java.util.List;

public interface RoomService {
    Room create(Room room);
    List<Room> getAll();
    Room getById(Long id);
    Room update(Long id,Room room);
    List<Room> getRoomsByCategoryName(String categoryName);
    List<Room> getRoomsByNumber(String roomNumber);
}
