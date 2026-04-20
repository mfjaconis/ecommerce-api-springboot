package br.com.jaconiscorp.ecommerce.controller;

import br.com.jaconiscorp.ecommerce.model.Orders;
import br.com.jaconiscorp.ecommerce.service.IOrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController()
@RequestMapping("/pedidos")
public class OrdersController {

    @Autowired
    private IOrdersService service;

    @GetMapping()
    public ArrayList<Orders> getAll(){ return service.getAll();}

    @GetMapping("/{id}")
    public Orders getById(@PathVariable Integer id){ return service.getById(id);}

    @PostMapping()
    public Orders create(@RequestBody Orders orders){
        return service.create(orders);
    }

    @PutMapping("/{id}")
    public Orders update(
            @PathVariable Integer id,
            @RequestBody Orders orders){
        return service.update(id, orders);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id){ return service.delete(id);}

}
