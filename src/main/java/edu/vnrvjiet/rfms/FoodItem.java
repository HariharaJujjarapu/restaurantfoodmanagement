package edu.vnrvjiet.rfms;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodItem {
    private Integer foodId;
    private String name;
    private String description;
    private Double price;
    private String category;
    private Boolean available;
}
