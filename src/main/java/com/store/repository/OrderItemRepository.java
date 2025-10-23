package com.store.repository;



import com.store.store.webservice.OrderItem;
import javax.ejb.Stateless;
import javax.persistence.*;
import java.util.List;

@Stateless
public class OrderItemRepository {

    @PersistenceContext(unitName = "storePU")
    private EntityManager em;

    public OrderItem findById(Long id) {
        return em.find(OrderItem.class, id);
    }

    public List<OrderItem> findAll() {
        return em.createQuery("SELECT o FROM OrderItem o", OrderItem.class).getResultList();
    }

    public void create(OrderItem item) {
        em.persist(item);
    }

    public OrderItem update(OrderItem item) {
        return em.merge(item);
    }

    public void delete(Long id) {
        OrderItem item = findById(id);
        if (item != null) em.remove(item);
    }
}