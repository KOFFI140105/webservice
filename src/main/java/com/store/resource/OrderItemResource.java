package com.store.resource;


import com.store.service.OrderItemService;
import com.store.store.webservice.OrderItem;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/orderitems")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderItemResource {

    @Inject
    private OrderItemService service;

    @GET
    public List<OrderItem> getAll() {
        return service.getAllItems();
    }

    @GET
    @Path("/{id}")
    public OrderItem getById(@PathParam("id") Long id) {
        return service.getItem(id);
    }

    @POST
    public void create(OrderItem item) {
        service.addItem(item);
    }

    @PUT
    @Path("/{id}")
    public OrderItem update(@PathParam("id") int id, OrderItem item) {
        item.setId(id);
        return service.updateItem(item);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.removeItem(id);
    }
}