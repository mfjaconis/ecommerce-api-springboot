package br.com.jaconiscorp.ecommerce.controller;

import br.com.jaconiscorp.ecommerce.model.Product;
import br.com.jaconiscorp.ecommerce.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController()
@RequestMapping("/produtos")
public class ProductController {

    @Autowired
    private IProductService service;

    @GetMapping()
    public ArrayList<Product> getAll(){ return service.getAll();}

    @GetMapping("/{id}")
    public Product getById(@PathVariable Integer id){ return service.getById(id);}

    @PostMapping()
    public Product create(@RequestBody Product product){
        return service.create(product);
    }

    @PutMapping("/{id}")
    public Product update(
            @PathVariable Integer id,
            @RequestBody Product product){
        return service.update(id, product);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id){ return  service.delete(id);}
}
