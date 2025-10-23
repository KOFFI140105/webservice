/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.service;


import com.store.repository.PurchaseOrderRepository;
import com.store.store.webservice.PurchaseOrder;

import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.List;

@Stateless
public class PurchaseOrderService {

    @Inject
    private PurchaseOrderRepository repository;

    public List<PurchaseOrder> getAllOrders() {
        return repository.findAll();
    }

    public PurchaseOrder getOrder(Long id) {
        return repository.findById(id);
    }

    public void addOrder(PurchaseOrder order) {
        repository.create(order);
    }

    public PurchaseOrder updateOrder(PurchaseOrder order) {
        return repository.update(order);
    }

    public void removeOrder(Long id) {
        repository.delete(id);
    }
}
