package edu.vnrvjiet.rfms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RestaurantFoodManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(RestaurantFoodManagementApplication.class, args);
        System.out.println("Restaurant Food Management running...");
    }
}
