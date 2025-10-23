/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.store.resource;

import com.store.service.PurchaseOrderService;
import com.store.store.webservice.PurchaseOrder;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/purchaseorders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PurchaseOrderResource {

    @Inject
    private PurchaseOrderService service;

    @GET
    public List<PurchaseOrder> getAll() {
        return service.getAllOrders();
    }

    @GET
    @Path("/{id}")
    public PurchaseOrder getById(@PathParam("id") Long id) {
        return service.getOrder(id);
    }

    @POST
    public void create(PurchaseOrder order) {
        service.addOrder(order);
    }

    @PUT
    @Path("/{id}")
    public PurchaseOrder update(@PathParam("id") Long id, PurchaseOrder order) {
        order.setId(id);
        return service.updateOrder(order);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.removeOrder(id);
    }
}
