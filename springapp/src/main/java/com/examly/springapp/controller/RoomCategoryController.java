package com.examly.springapp.controller;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;



@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    private final RoomCategoryService service;

    public RoomCategoryController(RoomCategoryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> addRoomCategory(@RequestBody(required = false) RoomCategory roomCategory) {
        if (roomCategory == null) {
            return ResponseEntity.badRequest().build();
        }
        RoomCategory created = service.create(roomCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<?> getAllRoomCategories() {
        List<RoomCategory> categories = service.getAll();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRoomCategoryById(@PathVariable Long id) {
        RoomCategory category = service.getById(id);
        if (category == null) {
            return ResponseEntity.status(404).body("Room category not found");
        }
        return ResponseEntity.ok(category);
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<?> getRoomCategoriesPaginated(@PathVariable int pageNumber, @PathVariable int pageSize) {
        List<RoomCategory> categories = service.getAll();
        
        Map<String, Object> pageable = new HashMap<>();
        pageable.put("pageNumber", pageNumber);
        pageable.put("pageSize", pageSize);
        
        Map<String, Object> sort = new HashMap<>();
        sort.put("sorted", false);
        pageable.put("sort", sort);
        
        Map<String, Object> response = new HashMap<>();
        response.put("content", categories);
        response.put("pageable", pageable);
        response.put("totalElements", categories.size());
        response.put("totalPages", (categories.size() + pageSize - 1) / pageSize);
        
        return ResponseEntity.ok(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRoomCategory(@PathVariable Long id, @RequestBody RoomCategory roomCategory) {
        RoomCategory updated = service.update(id, roomCategory);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }
}
