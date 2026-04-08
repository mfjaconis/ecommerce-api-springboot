package br.com.jaconiscorp.ecommerce.controller;

import br.com.jaconiscorp.ecommerce.model.Department;
import br.com.jaconiscorp.ecommerce.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/departamentos")
public class DepartmentController {

    @Autowired
    private IDepartmentService service;

    @GetMapping()
    public ArrayList<Department> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public  Department getById(@PathVariable Integer id){ return service.getById(id);}

    @PostMapping()
    public Department create(@RequestBody Department department){
        return service.create(department);
    }

    @PutMapping("/{id}")
    public Department update(
            @PathVariable Integer id,
            @RequestBody Department department){
    return service.update(id, department);
    }

    @DeleteMapping("/{id}")
    public String deleteByiD(@PathVariable Integer id){
       return service.deleteById(id);
    }


}

