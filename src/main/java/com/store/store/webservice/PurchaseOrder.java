/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.store.webservice;

import java.sql.Struct;
import java.time.LocalDate;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToOne;

/**
 *
 * @author User
 */
@Entity
public class PurchaseOrder {

    @Id
    @GeneratedValue
    private String id;
    private LocalDate date;
    private String statuts;
    @OneToOne(mappedBy = "Purchase", cascade = CascadeType.ALL)
    private List<OrderItem> orders;

    // constructeur par defaut
    public PurchaseOrder() {

    }
    //constructeur paramétré

    public PurchaseOrder(String id, LocalDate date, String status) {
        this.id = id;
        this.date = date;
        this.statuts = status;

    }

    //getters
    public String getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getStatuts() {
        return statuts;
    }
    //setters

    public void setId(String id) {
        this.id = id;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setStatus(String statuts) {

    }

}
