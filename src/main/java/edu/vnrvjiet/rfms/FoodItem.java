package edu.vnrvjiet.rfms;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class FoodItem {

    @Id
    private Integer foodId;

    private String name;

    private String description;

    private Double price;

    private String category;   // e.g., STARTER, MAIN_COURSE, DESSERT

    private Boolean available; // true = available, false = not available
}
