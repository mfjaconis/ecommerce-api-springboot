package br.com.jaconiscorp.ecommerce.dao;
import org.springframework.data.repository.CrudRepository;

import br.com.jaconiscorp.ecommerce.model.Department;

import java.util.Optional;

public interface DepartmentDao extends CrudRepository<Department, Integer> {
    Optional<Department> findByName(String name);
}
