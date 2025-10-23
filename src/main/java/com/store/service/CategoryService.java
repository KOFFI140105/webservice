package com.store.service;

import com.store.repository.CategoryRepository;
import com.store.store.webservice.Category;

import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.List;

@Stateless
public class CategoryService {

    @Inject
    private CategoryRepository repository;

    public List<Category> getAllCategories() {
        return repository.findAll();
    }

    public Category getCategory(Long id) {
        return repository.findById(id);
    }

    public void addCategory(Category category) {
        repository.create(category);
    }

    public Category updateCategory(Category category) {
        return repository.update(category);
    }

    public void removeCategory(Long id) {
        repository.delete(id);
    }
}