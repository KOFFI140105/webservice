/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.store.webservice;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

/**
 *
 * @author User
 */
@Entity
public class OrderItem {
    @Id
    @GeneratedValue
    private int id;
    private String quantity;
@ManyToOne
    private PurchaseOrder purchaseOrder;
    
    @ManyToOne
    private Product product;    // contsructeur par défaut
    public OrderItem() {

    }

    public OrderItem(int id, String quantity) {
        this.id = id;
        this.quantity = quantity;
    }

    //getters
    public int getId() {
        return id;
    }

    public String getQuantity() {
        return quantity;
    }
    //setters

    public void setId(int id) {
        this.id =id;

    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;

    }

    public Object getProduct() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void setProduct(Product product) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
