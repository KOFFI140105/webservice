/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.store.webservice;

import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

/**
 *
 * @author User
 */
@Entity
public class Product { 
    private String id;
    private String name;
    private String price;
    @ManyToOne
    public Category category;

    @OneToMany
    public OrderItem orderItem;
    
    // contructeur par défaut
    
    public Product(){
        
    }
    //constructeur  paramétré
    
    public Product(String id,String name,String price){
        this.id=id;
        this.name = name;
        this.price = price;
    }
    //getters 
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getPrice(){
        return price;
    }
    
    //setters
    
    public void setId(String id){
        this.id= id;
        
    }
    public  void setName(String name){
        this.name = name;
    }
    public void setPrice(String price){
        this.price = price;
    }
    
}
