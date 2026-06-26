package com.jtspringproject.JtSpringProject.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jtspringproject.JtSpringProject.dao.categoryDao;
import com.jtspringproject.JtSpringProject.models.Category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class categoryService {
	private final categoryDao categoryDao;
	
	@Autowired
	public categoryService(categoryDao categoryDao) {
		this.categoryDao = categoryDao;
	}
	
	public Category addCategory(String name) {
		if (this.categoryDao == null) {
			throw new IllegalStateException("categoryDao is not initialized");
	}
		return this.categoryDao.addCategory(name);
	}
	
	public List<Category> getCategories(){
		if (this.categoryDao == null) {
			throw new IllegalStateException("categoryDao is not initialized");
	}
		return this.categoryDao.getCategories();
	}
	
	public Boolean deleteCategory(int id) {
		if (this.categoryDao == null) {
			throw new IllegalStateException("categoryDao is not initialized");
	}
		return this.categoryDao.deletCategory(id);
	}
	
	public Category updateCategory(int id,String name) {
		if (this.categoryDao == null) {
			throw new IllegalStateException("categoryDao is not initialized");
	}
		return this.categoryDao.updateCategory(id, name);
	}
	
	public Category getCategory(int id) {
		if (this.categoryDao == null) {
			throw new IllegalStateException("categoryDao is not initialized");
	}
		return this.categoryDao.getCategory(id);
	}
	}
