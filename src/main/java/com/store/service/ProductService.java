/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.service;


import com.store.repository.ProductRepository;
import com.store.store.webservice.Product;

import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.List;

@Stateless
public class ProductService {

    @Inject
    private ProductRepository repository;

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProduct(Long id) {
        return repository.findById(id);
    }

    public void addProduct(Product product) {
        repository.create(product);
    }

    public Product updateProduct(Product product) {
        return repository.update(product);
    }

    public void removeProduct(Long id) {
        repository.delete(id);
    }
}
