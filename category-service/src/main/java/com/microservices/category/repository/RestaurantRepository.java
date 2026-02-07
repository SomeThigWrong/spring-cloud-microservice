package com.microservices.category.repository;

import com.microservices.category.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    Optional<Restaurant> findByPlantCode(String plantCode);
    Optional<Restaurant> findByPlantName(String plantName);
}


