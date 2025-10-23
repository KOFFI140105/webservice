/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.Mapper;

import com.store.dto.CustomerDTO;
import com.store.service.Customer;

public class CustomerMapper {

    public static CustomerDTO toDTO(Customer entity) {
        if (entity == null) return null;
        CustomerDTO dto = new CustomerDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setEmail(entity.getEmail());
        return dto;
    }

    public static Customer toEntity(CustomerDTO dto) {
        if (dto == null) return null;
        Customer entity = new Customer(dto.getId(), dto.getName(), dto.getEmail());
        return entity;
    }
}
