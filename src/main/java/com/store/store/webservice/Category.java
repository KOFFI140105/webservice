/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.store.webservice;

import javax.persistence.Entity;
import javax.persistence.OneToMany;

/**
 *
 * @author User
 */@Entity
public class Category {
    private int id;
    private String name;
    @OneToMany
    public Product product;
  
    //constructeur par défaut
    public Category(){
        
     }
    
    //constructeur paramétré
  
  
    
    public Category(int id ,String name){
         this.id= id;
          this.name = name;
        
    }
    //getters
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    //setters 
    
    public void setId(int id){
        this.id=id;
    }
    public void setName(String name){
        this.name = name;
    }
    
}
