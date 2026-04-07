package br.com.jaconiscorp.ecommerce.service;


import br.com.jaconiscorp.ecommerce.model.Department;

import java.util.ArrayList;

public interface IDepartmentService {
    public ArrayList<Department> getAll();
    public Department getById(Integer id);
    public Department create(Department createNewDepartment);
    public Department update(Integer id, Department updateDepartment);
    public String deleteById(Integer id);
}
