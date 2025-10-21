/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.store.webservice;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

/**
 *
 * @author User
 */
@Entity
public class OrderItem {
    @id
    @GeneratedValue
    private String id;
    private String quantity;
@ManyToOne
    private PurchaseOrder purchaseOrder;
    
    @ManyToOne
    private Product product;    // contsructeur par défaut
    public OrderItem() {

    }

    public OrderItem(String id, String quantity) {
        this.id = id;
        this.quantity = quantity;
    }

    //getters
    public String getId() {
        return id;
    }

    public String getQuantity() {
        return quantity;
    }
    //setters

    public void setId(String id) {
        this.id = id;

    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;

    }
}
