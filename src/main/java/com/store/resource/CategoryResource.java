package com.store.resource;

import com.store.service.CategoryService;
import com.store.store.webservice.Category;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoryResource {

    @Inject
    private CategoryService service;

    @GET
    public List<Category> getAll() {
        return service.getAllCategories();
    }

    @GET
    @Path("/{id}")
    public Category getById(@PathParam("id") Long id) {
        return service.getCategory(id);
    }

    @POST
    public void create(Category category) {
        service.addCategory(category);
    }

    @PUT
    @Path("/{id}")
    public Category update(@PathParam("id") int id, Category category) {
        category.setId(id);
        return service.updateCategory(category);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        service.removeCategory(id);
    }
}