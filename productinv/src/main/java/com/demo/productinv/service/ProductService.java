package com.demo.productinv.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.productinv.model.Product;
import com.demo.productinv.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

  
    public Product save(Product p) {
        return repo.save(p);
    }

    // Get all products
    public List<Product> getAll() {
        return repo.findAll();
    }

   
    public Product update(int id, Product newData) {
        Product p = repo.findById(id).orElse(null);
        if(p != null){
            p.setName(newData.getName());
            p.setPrice(newData.getPrice());
            p.setQuantity(newData.getQuantity());
            return repo.save(p);
        }
        return null;
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

        public Product getByName(String name) {
        return repo.findByName(name).orElseGet(() -> {
            Product p = new Product();
            p.setName(name);
            p.setPrice(0);
            p.setQuantity(0);
            return p;
        });
    }
}