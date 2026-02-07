package com.microservices.category.service;

import com.microservices.category.entity.Restaurant;
import com.microservices.category.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RestaurantService {
    
    @Autowired
    private RestaurantRepository restaurantRepository;
    
    public Restaurant createRestaurant(Restaurant restaurant) {
        // Check if plant code already exists
        Optional<Restaurant> existing = restaurantRepository.findByPlantCode(restaurant.getPlantCode());
        if (existing.isPresent()) {
            throw new RuntimeException("Restaurant with plant code " + restaurant.getPlantCode() + " already exists");
        }
        return restaurantRepository.save(restaurant);
    }
    
    public Restaurant getRestaurantById(Long plantId) {
        return restaurantRepository.findById(plantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + plantId));
    }
    
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }
    
    public Restaurant updateRestaurant(Long plantId, Restaurant restaurant) {
        Restaurant existingRestaurant = getRestaurantById(plantId);
        
        // Check if the new plant code conflicts with another restaurant
        Optional<Restaurant> existing = restaurantRepository.findByPlantCode(restaurant.getPlantCode());
        if (existing.isPresent() && !existing.get().getPlantId().equals(plantId)) {
            throw new RuntimeException("Restaurant with plant code " + restaurant.getPlantCode() + " already exists");
        }
        
        existingRestaurant.setPlantCode(restaurant.getPlantCode());
        existingRestaurant.setPlantName(restaurant.getPlantName());
        
        return restaurantRepository.save(existingRestaurant);
    }
    
    public void deleteRestaurant(Long plantId) {
        Restaurant restaurant = getRestaurantById(plantId);
        restaurantRepository.delete(restaurant);
    }
    
    public Optional<Restaurant> findByPlantCode(String plantCode) {
        return restaurantRepository.findByPlantCode(plantCode);
    }
}


