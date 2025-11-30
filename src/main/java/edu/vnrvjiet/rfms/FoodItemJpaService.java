package edu.vnrvjiet.rfms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Profile("!no-db")
public class FoodItemJpaService implements IFoodItemService {

    @Autowired
    private FoodItemRepository foodItemRepository;

    @Override
    public FoodItem save(FoodItem foodItem) {
        return foodItemRepository.save(foodItem);
    }

    @Override
    public Optional<FoodItem> findById(Integer foodId) {
        return foodItemRepository.findById(foodId);
    }

    @Override
    public Optional<FoodItem> findByName(String name) {
        return foodItemRepository.findByName(name);
    }

    @Override
    public List<FoodItem> findAll() {
        return foodItemRepository.findAll();
    }

    @Override
    public void deleteById(Integer foodId) {
        foodItemRepository.deleteById(foodId);
    }
}
