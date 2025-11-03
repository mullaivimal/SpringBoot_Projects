package com.example.library_management_System.service_implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.library_management_System.entity.Category;
import com.example.library_management_System.repository.CategoryRepository;
import com.example.library_management_System.service.CategoryService;

@Service
public class CategoryServiceImple implements CategoryService {

	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public Category saveCategory(Category category) {
		return categoryRepository.save(category);
	}

	@Override
	public List<Category> getAllCategories() {
		return categoryRepository.findAll();
	}

	@Override
	public Category getCategory(long id) {
		return categoryRepository.findById(id).orElseThrow(()->new RuntimeException("Category with "+id+" is not Found"));
	}
}
