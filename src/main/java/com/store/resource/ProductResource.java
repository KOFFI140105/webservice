/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.resource;


import com.store.service.ProductService;
import com.store.store.webservice.Product;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;
import javax.persistence.Id;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    @Inject
    private ProductService service;

    @GET
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @GET
    @Path("/{id}")
    public Product getById(@PathParam("id") Long id) {
        return service.getProduct(id);
    }

    @POST
    public void create(Product product) {
        service.addProduct(product);
    }

    @PUT
    @Path("/{id}")
    public Product update(@PathParam("id") Long id, Product product) {
        String Id = null;
        product.setId(Id);
        return service.updateProduct(product);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.removeProduct(id);
    }
}
