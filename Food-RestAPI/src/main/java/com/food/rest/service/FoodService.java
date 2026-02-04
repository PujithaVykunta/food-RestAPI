package com.food.rest.service;

import java.util.List;
import com.food.rest.entity.Food;

public interface FoodService {

	String saveFood(Food food);
	
	List<Food>getallFood();
	
	void deleteFoodById(int id);
	
	Food updateFoodById(int id,Food food);
	
	Food partialupdateFoodById(int id,Food food);
	
	Food getFoodById(int id);
	
}
