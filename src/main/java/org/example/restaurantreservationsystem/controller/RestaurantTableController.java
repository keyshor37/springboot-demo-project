package org.example.restaurantreservationsystem.controller;

import org.example.restaurantreservationsystem.entity.RestaurantTable;
import org.example.restaurantreservationsystem.service.RestaurantTableService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tables")
public class RestaurantTableController {

    private final RestaurantTableService restaurantTableService;

    public RestaurantTableController(RestaurantTableService restaurantTableService) {
        this.restaurantTableService = restaurantTableService;
    }

    @GetMapping
    public List<RestaurantTable> getAllTables() {
        return restaurantTableService.getAllTables();
    }

    @PostMapping
    public RestaurantTable createTable(@RequestBody RestaurantTable restaurantTable) {
        return restaurantTableService.saveTable(restaurantTable);
    }

    @PutMapping("/{id}")
    public RestaurantTable updateTable(@PathVariable Long id,
                                       @RequestBody RestaurantTable restaurantTable) {
        return restaurantTableService.updateTable(id, restaurantTable);
    }

    @DeleteMapping("/{id}")
    public void deleteTable(@PathVariable Long id) {
        restaurantTableService.deleteTable(id);
    }
}