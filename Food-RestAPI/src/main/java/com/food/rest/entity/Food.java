package com.food.rest.entity;

import jakarta.persistence.Entity;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Entity
//@AllArgsConstructor
//@NoArgsConstructor
public class Food {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int foodId;
//	@NotNull(message="food name must be  not null")
//	@NotEmpty(message="food name should not be empty")
//	@NotBlank(message="food name must not be null/empty doesnot take space also")
//	@Size(min=3,message="minimum charecter must be 3")
	
//	@Min( value = 1,message="quantity must be atleast one")
//	@Max(value=10,message="quantity must be atmost 10")
//	private int quantity;
	@Email
//	private String email;
//	@Pattern(regexp="[0-9]{10}",message="phone number must between 0 9")
//	private String phone;
	private String foodName;
	private String Category;
	private double price;
}
