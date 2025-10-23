/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.repository;



import com.store.store.webservice.PurchaseOrder;
import javax.ejb.Stateless;
import javax.persistence.*;
import java.util.List;

@Stateless
public class PurchaseOrderRepository {

    @PersistenceContext(unitName = "storePU")
    private EntityManager em;

    public PurchaseOrder findById(Long id) {
        return em.find(PurchaseOrder.class, id);
    }

    public List<PurchaseOrder> findAll() {
        return em.createQuery("SELECT p FROM PurchaseOrder p", PurchaseOrder.class).getResultList();
    }

    public void create(PurchaseOrder order) {
        em.persist(order);
    }

    public PurchaseOrder update(PurchaseOrder order) {
        return em.merge(order);
    }

    public void delete(Long id) {
        PurchaseOrder order = findById(id);
        if (order != null) em.remove(order);
    }
}
