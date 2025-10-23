/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.Mapper;

import com.store.dto.OrderItemDTO;
import com.store.store.webservice.OrderItem;
import com.store.store.webservice.Product;

/**
 *
 * @author User
 */
public class OrderItemMapper {

    public OrderItemDTO toDTO(OrderItem item) {
        if (item == null) {
            return null;
        }
        OrderItemDTO dto = new OrderItemDTO();
        dto.setQuantity(item.getQuantity());
        if (item.getProduct() != null) {
            dto.setPproductId(item.getProduct().getId());
        }
        return dto;
    }

    public OrderItem toEntity(OrderItemDTO dto) {
        if (dto == null) {
            return null;
        }
        OrderItem item = new OrderItem();

        item.setQuantity(dto.getQuantity());

        if (dto.getProductId() != 0) {
             Product product = new Product();
            product.setId(dto.getProductId());
            item.setProduct(product);
        }
        return item;
    }
}
