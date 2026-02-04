package com.food.rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.rest.entity.Food;
import com.food.rest.repository.FoodRepo;
@Service
public class FoodServiceImple implements FoodService {

	@Autowired
	FoodRepo frepo;
	
	@Override
	public String saveFood(Food food) {
		
		 frepo.save(food);
		 return "saved sucessfully";
	}

	@Override
	public List<Food> getallFood() {
		
		return frepo.findAll();
	}

	@Override
	public void deleteFoodById(int id) {
		
		frepo.deleteById(id);
	}

	@Override
	public Food updateFoodById(int id,Food food) {
		Food existingfood=frepo.findById(id).orElse(null);
		if(existingfood!=null) {
			
			existingfood.setFoodName(food.getFoodName());
			existingfood.setCategory(food.getCategory());
			existingfood.setPrice(food.getPrice());
			return frepo.save(existingfood);
		}
		return null;
	}

	@Override
	public Food partialupdateFoodById(int id, Food food) {
		
		Food existingfood=frepo.findById(id).orElse(null);
		if(existingfood!=null) {
			if(food.getFoodName()!=null) {
			existingfood.setFoodName(food.getFoodName());
			}
			if(food.getCategory()!=null) {
			existingfood.setCategory(food.getCategory());
			}
			if(food.getPrice()!=0) {
			existingfood.setPrice(food.getPrice());
			}
			return frepo.save(existingfood);
		}
		return null;
	}

	@Override
	public Food getFoodById(int id) {
		
		return frepo.findById(id).orElse(null);
	}
	

}
