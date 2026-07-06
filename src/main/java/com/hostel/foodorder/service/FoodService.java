package com.hostel.foodorder.service;

import com.hostel.foodorder.entity.FoodItem;
import com.hostel.foodorder.exception.ResourceNotFoundException;
import com.hostel.foodorder.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    @Autowired
    public FoodService(FoodRepository foodRepository) { this.foodRepository = foodRepository; }

    public List<FoodItem> getAllFoods() { return foodRepository.findAll(); }

    public FoodItem addFood(FoodItem item) {
        return foodRepository.save(item);
    }

    public FoodItem updateFood(Long id, FoodItem newItem) {
        return foodRepository.findById(id).map(existing -> {
            existing.setName(newItem.getName());
            existing.setDescription(newItem.getDescription());
            existing.setPrice(newItem.getPrice());
            existing.setCategory(newItem.getCategory());
            existing.setAvailable(newItem.getAvailable());
            return foodRepository.save(existing);
        }).orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", id));
    }

    public void deleteFood(Long id) {
        FoodItem f = foodRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", id));
        foodRepository.delete(f);
    }

    public FoodItem getFoodById(Long id) {
        return foodRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", id));
    }
}