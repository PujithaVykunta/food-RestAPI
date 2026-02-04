package com.food.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.food.rest.entity.Food;
@Repository
public interface FoodRepo extends JpaRepository<Food, Integer> {

	

}
