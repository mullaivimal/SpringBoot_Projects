package com.example.library_management_System.service;

import java.util.List;

import com.example.library_management_System.entity.Category;

public interface CategoryService {

	Category saveCategory(Category category);
	
	Category getCategory(long id);
	
	List<Category> getAllCategories();
}
