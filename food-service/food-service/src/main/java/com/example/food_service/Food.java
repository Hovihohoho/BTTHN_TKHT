package com.example.food_service;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "foods")
@Data
class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private double price;
    private String description;

    public Food() {
    }

    public Food(String name, double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }
}

interface FoodRepository extends JpaRepository<Food, Long> {
}

@RestController
@RequestMapping("/api/foods")
@CrossOrigin(origins = "*")
class FoodController {

    @Autowired
    private FoodRepository foodRepository;

    // Tự động thêm data mẫu khi chạy app
    @PostConstruct
    public void seedData() {
        if (foodRepository.count() == 0) {
            foodRepository.save(new Food("Phở Bò", 45000, "Phở bò tái nạm"));
            foodRepository.save(new Food("Cơm Tấm", 40000, "Cơm tấm sườn bì chả"));
        }
    }

    @GetMapping
    public List<Food> getAllFoods() {
        return foodRepository.findAll();
    }

    @PostMapping
    public Food addFood(@RequestBody Food food) {
        return foodRepository.save(food);
    }

    @PutMapping("/{id}")
    public Food updateFood(@PathVariable Long id, @RequestBody Food foodDetails) {
        Food food = foodRepository.findById(id).orElseThrow();
        food.setName(foodDetails.getName());
        food.setPrice(foodDetails.getPrice());
        food.setDescription(foodDetails.getDescription());
        return foodRepository.save(food);
    }

    @DeleteMapping("/{id}")
    public void deleteFood(@PathVariable Long id) {
        foodRepository.deleteById(id);
    }
}
