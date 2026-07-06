error id: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/controller/FoodController.java:jakarta/validation/Valid#
file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/controller/FoodController.java
empty definition using pc, found symbol in pc: jakarta/validation/Valid#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 170
uri: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/controller/FoodController.java
text:
```scala
package com.hostel.foodorder.controller;

import com.hostel.foodorder.entity.FoodItem;
import com.hostel.foodorder.service.FoodService;
import jakarta.validation.Vali@@d;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class FoodController {

    private final FoodService foodService;

    @Autowired
    public FoodController(FoodService foodService) { this.foodService = foodService; }

    @GetMapping
    public ResponseEntity<List<FoodItem>> getAllFoods() {
        return ResponseEntity.ok(foodService.getAllFoods());
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping
    public ResponseEntity<FoodItem> addFood(@Valid @RequestBody FoodItem item) {
        return ResponseEntity.ok(foodService.addFood(item));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<FoodItem> updateFood(@PathVariable Long id, @Valid @RequestBody FoodItem item) {
        return ResponseEntity.ok(foodService.updateFood(id, item));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFood(@PathVariable Long id) {
        foodService.deleteFood(id);
        return ResponseEntity.noContent().build();
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: jakarta/validation/Valid#