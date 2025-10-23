/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.service;

import com.store.repository.CustomerRepository;
import java.util.List;
import javax.ejb.Stateless;
import javax.inject.Inject;

/**
 *
 * @author User
 */
@Stateless
public class CustomerService {

    @Inject
    private CustomerRepository repository;

    public List<Customer> getAllCustomers() {
        return repository.finAl();
    }

    public Customer getCustomer(Long id) {
        return repository.findById(id);
    }

    public void addCustomer(Customer customer) {
        repository.create(customer);
    }

    public Customer updateCustomer(Customer customer) {
        return repository.update(customer);
    }

    public void removeCustomer(Long id) {
        repository.delete(id);
    }
}
