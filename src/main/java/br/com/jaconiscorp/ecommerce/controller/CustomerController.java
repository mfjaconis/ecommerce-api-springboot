package br.com.jaconiscorp.ecommerce.controller;

import br.com.jaconiscorp.ecommerce.model.Customer;
import br.com.jaconiscorp.ecommerce.model.Department;
import br.com.jaconiscorp.ecommerce.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.UUID;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private ICustomerService service;

    @GetMapping()
    public ArrayList<Customer> getAll(){ return service.getAll();}

    @GetMapping("/{id}")
    public Customer getById(@PathVariable UUID id){ return service.getById(id);}

    @PostMapping()
    public Customer create(@RequestBody Customer customer){
        return service.create(customer);
    }

    @PutMapping("/{id}")
    public Customer update(
            @PathVariable UUID id,
            @RequestBody Customer customer){
        return service.update(id, customer);
    }

    @DeleteMapping("/{id}")
    public String deleteByiD(@PathVariable UUID id){ return  service.deleteById(id);}
}
