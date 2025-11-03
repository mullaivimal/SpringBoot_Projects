package com.example.library_management_System.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.library_management_System.entity.Category;
import com.example.library_management_System.service.CategoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Category API", description = "CRUD operation on Category")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;
	
	@PostMapping("/categories")
	@Operation(summary = "Save Category")
	public Category createCategory(@RequestBody Category category) {
		return categoryService.saveCategory(category);
	}
	
	@GetMapping("/categories")
	@Operation(summary = "Get All Category")
	public List<Category> getAllcategories(){
		return  categoryService.getAllCategories();
	}
}
