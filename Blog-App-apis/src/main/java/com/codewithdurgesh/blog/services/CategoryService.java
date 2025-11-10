package com.codewithdurgesh.blog.services;

import java.util.List;

import com.codewithdurgesh.blog.payloads.CategoryDto;

public interface CategoryService {
	
	// category
	public CategoryDto createCategory(CategoryDto categoryDto);
	
	// update
	public CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId);
	
	
	//delete
	public CategoryDto deleteCategory(Integer categoryId);
	
	// get
	public CategoryDto getCategory(Integer categoryId);
	
	// get All
	List<CategoryDto>getCategories();
	
}
