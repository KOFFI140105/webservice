/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.repository;


import com.store.store.webservice.Category;
import javax.ejb.Stateless;
import javax.persistence.*;
import java.util.List;

@Stateless
public class CategoryRepository {

    @PersistenceContext(unitName = "storePU")
    private EntityManager em;

    public Category findById(Long id) {
        return em.find(Category.class, id);
    }

    public List<Category> findAll() {
        return em.createQuery("SELECT c FROM Category c", Category.class).getResultList();
    }

    public void create(Category category) {
        em.persist(category);
    }

    public Category update(Category category) {
        return em.merge(category);
    }

    public void delete(Long id) {
        Category category = findById(id);
        if (category != null) em.remove(category);
    }
}
