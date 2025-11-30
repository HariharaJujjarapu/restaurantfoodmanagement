package edu.vnrvjiet.rfms;

import java.util.List;
import java.util.Optional;

public interface IFoodItemService {
    FoodItem save(FoodItem foodItem);

    Optional<FoodItem> findById(Integer foodId);

    Optional<FoodItem> findByName(String name);

    List<FoodItem> findAll();

    void deleteById(Integer foodId);
}
