package edu.vnrvjiet.rfms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("rfms")
public class FoodItemController {

    @Autowired
    private IFoodItemService foodItemService;

    @PostMapping("addOne")
    public ResponseEntity<FoodItem> addOneFoodItem(@RequestBody FoodItem foodItem) {
        return saveFoodItem(foodItem);
    }

    @GetMapping("findAll")
    public ResponseEntity<List<FoodItem>> findAllFoodItems() {
        var list = foodItemService.findAll();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("findById")
    public ResponseEntity<FoodItem> findFoodItemById(@RequestParam Integer foodId) {
        var foodItem = foodItemService.findById(foodId);
        return new ResponseEntity<>(foodItem.orElse(null), HttpStatus.OK);
    }

    @DeleteMapping("deleteById")
    public ResponseEntity<Void> deleteFoodItemById(@RequestParam Integer foodId) {
        foodItemService.deleteById(foodId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("update")
    public ResponseEntity<FoodItem> updateFoodItem(@RequestBody FoodItem foodItem) {
        return saveFoodItem(foodItem);
    }

    private ResponseEntity<FoodItem> saveFoodItem(FoodItem foodItem) {
        foodItem = foodItemService.save(foodItem);
        return new ResponseEntity<>(foodItem, HttpStatus.OK);
    }
}
