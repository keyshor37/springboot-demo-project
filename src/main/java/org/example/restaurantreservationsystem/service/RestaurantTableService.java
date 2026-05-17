package org.example.restaurantreservationsystem.service;

import org.example.restaurantreservationsystem.entity.RestaurantTable;
import org.example.restaurantreservationsystem.repository.RestaurantTableRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantTableService {

    private final RestaurantTableRepository restaurantTableRepository;

    public RestaurantTableService(RestaurantTableRepository restaurantTableRepository) {
        this.restaurantTableRepository = restaurantTableRepository;
    }

    public List<RestaurantTable> getAllTables() {
        return restaurantTableRepository.findAll();
    }

    public RestaurantTable saveTable(RestaurantTable restaurantTable) {
        return restaurantTableRepository.save(restaurantTable);
    }

    public void deleteTable(Long id) {
        restaurantTableRepository.deleteById(id);
    }

    public RestaurantTable updateTable(Long id, RestaurantTable updatedTable) {
        RestaurantTable existingTable = restaurantTableRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Table not found"));

        existingTable.setTableNumber(updatedTable.getTableNumber());
        existingTable.setCapacity(updatedTable.getCapacity());
        existingTable.setLocation(updatedTable.getLocation());
        existingTable.setAvailable(updatedTable.getAvailable());

        return restaurantTableRepository.save(existingTable);
    }
}