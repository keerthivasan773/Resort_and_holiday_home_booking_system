package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import java.util.*;

public interface RoomCategoryService {
    RoomCategory create(RoomCategory roomCategory);
    List<RoomCategory> getAll();
    RoomCategory getById(Long id);
    RoomCategory update(Long id, RoomCategory roomCategory);
}
