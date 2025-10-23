/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.service;
import com.store.repository.OrderItemRepository;
import com.store.store.webservice.OrderItem;

import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.List;

@Stateless
public class OrderItemService {

    @Inject
    private OrderItemRepository repository;

    public List<OrderItem> getAllItems() {
        return repository.findAll();
    }

    public OrderItem getItem(Long id) {
        return repository.findById(id);
    }

    public void addItem(OrderItem item) {
        repository.create(item);
    }

    public OrderItem updateItem(OrderItem item) {
        return repository.update(item);
    }

    public void removeItem(Long id) {
        repository.delete(id);
    }
}
