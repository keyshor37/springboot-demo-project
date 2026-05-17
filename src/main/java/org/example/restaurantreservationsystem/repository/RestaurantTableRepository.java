package org.example.restaurantreservationsystem.repository;

import org.example.restaurantreservationsystem.entity.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantTableRepository extends JpaRepository<RestaurantTable, Long> {
}