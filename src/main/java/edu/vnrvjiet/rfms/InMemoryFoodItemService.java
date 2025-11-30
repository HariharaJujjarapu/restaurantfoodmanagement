package edu.vnrvjiet.rfms;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Profile("no-db")
public class InMemoryFoodItemService implements IFoodItemService {

    private final Map<Integer, FoodItem> foodStore = new HashMap<>();

    @Override
    public FoodItem save(FoodItem foodItem) {
        foodStore.put(foodItem.getFoodId(), foodItem);
        return foodItem;
    }

    @Override
    public Optional<FoodItem> findById(Integer id) {
        return Optional.ofNullable(foodStore.get(id));
    }

    @Override
    public Optional<FoodItem> findByName(String name) {
        return foodStore.values()
                .stream()
                .filter(item -> item.getName() != null && item.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    @Override
    public List<FoodItem> findAll() {
        return new ArrayList<>(foodStore.values());
    }

    @Override
    public void deleteById(Integer id) {
        foodStore.remove(id);
    }
}
