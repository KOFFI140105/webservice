/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.Mapper;

import com.store.dto.OrderDTO;
import com.store.store.webservice.PurchaseOrder;
import java.util.stream.Collectors;
import javax.ejb.Stateless;
import javax.inject.Inject;

/**
 *
 * @author User
 */
@Stateless
public class OrderMapper {

    @Inject
    private OrderItemMapper orderItemMapper;

    public OrderDTO toDTO(PurchaseOrder order) {
        if (order == null) {
            return null;
        }
        OrderDTO dto = new OrderDTO();
        dto.setId((int) order.getId());
        dto.setDate(order.getDate());
        dto.setStatus(order.getStatus());
        if (order.getCustomer() != null) {
            dto.setCustomerId(order.getCustomer().getId());
        }

        if (order.getOrderItem() != null) {
            dto.setOrderItems(
                order.getOrderItem().stream()
                     .map(orderItemMapper::toDTO)
                     .collect(Collectors.toList())
            );
        }
        return dto;
    }

    public PurchaseOrder toEntity(OrderDTO dto) {
        if (dto == null) {
            return null;
        }
        PurchaseOrder order = new PurchaseOrder();
        order.setDate(dto.getDate());
        order.setStatus(dto.getStatus());

        if (dto.getCustomerId() != 0) {
            Customer customer = new Customer();
            customer.setId(dto.getCustomerId());
            order.setCustomer(customer);
        }

        if (dto.getOrderItems() != null) {
            order.setOrderItems(
                dto.getOrderItems().stream()
                   .map(itemDTO -> {
                       OrderItem item = orderItemMapper.toEntity(itemDTO);
                       item.setPurchaseOrder(order);
                       return item;
                   })
                   .collect(Collectors.toList())
            );
        }
        return order;
    }
}
