package com.demo.productinv.controller;

import com.demo.productinv.model.Product;
import com.demo.productinv.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService service;

   
    @PostMapping
    public Product add(@RequestBody Product p) {
        return service.save(p);
    }

    
    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    
    @PutMapping("/{id}")
    public Product update(@PathVariable int id, @RequestBody Product p) {
        return service.update(id, p);
    }

  
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Deleted";
    }

    
    @GetMapping("/search/{name}")
    public Product getByName(@PathVariable String name) {
        return service.getByName(name);
    }
}