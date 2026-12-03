package com.facilcompra.controller;

import com.facilcompra.model.Product;
import com.facilcompra.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController @RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository repository;
    public ProductController(ProductRepository repository){this.repository=repository;}
    @GetMapping public List<Product> all(){return repository.findAll();}
    @GetMapping("/{id}") public Product one(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
    @PostMapping public Product create(@Valid @RequestBody Product product){product.setId(null);return repository.save(product);}
    @PutMapping("/{id}") public Product update(@PathVariable Long id,@Valid @RequestBody Product p){
        Product old=one(id); old.setName(p.getName());old.setDescription(p.getDescription());old.setPrice(p.getPrice());old.setPromotionalPrice(p.getPromotionalPrice());old.setStock(p.getStock());old.setCategory(p.getCategory());old.setImageUrl(p.getImageUrl());old.setSellerName(p.getSellerName());return repository.save(old);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repository.delete(one(id));}
}
