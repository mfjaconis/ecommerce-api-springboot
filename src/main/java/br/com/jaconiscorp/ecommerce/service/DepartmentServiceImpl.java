package br.com.jaconiscorp.ecommerce.service;

import br.com.jaconiscorp.ecommerce.dao.DepartmentDao;
import br.com.jaconiscorp.ecommerce.model.Department;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements IDepartmentService {
    @Autowired
    private DepartmentDao dao;

    @Override
    public ArrayList<Department> getAll() {
       return (ArrayList<Department>)dao.findAll();
    }

    @Override
    public Department getById(Integer id) {
        Department existingDepartment = dao.findById(id).orElse(null);

                if(existingDepartment == null){
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum departamento encontrado");
                }

        return existingDepartment;
    }

    @Override
    public Department create(Department createNewDepartment) {
        Optional<Department> departmentExist = dao.findByName(createNewDepartment.getName());

        if(createNewDepartment.getName() == null ||
                createNewDepartment.getName().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nome do departamento é obrigatório"
            );
        }

        if(createNewDepartment.getName().length() < 3){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O nome do departamento precisa conter pelo menos 3 letras."
            );
        }

        if(departmentExist.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Já existe um departamento com esse nome."
            );
        }

        return dao.save(createNewDepartment);
    }

    @Override
    public Department update(Integer id, Department updateDepartment) {
        Department existingDepartment = dao.findById(id).orElse(null);
        Optional<Department> departmentExist = dao.findByName(updateDepartment.getName());

        if(existingDepartment == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum departamento encontrado");
        }

        if(departmentExist.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Já existe um departamento com esse nome."
            );
        }

        if(updateDepartment.getName() != null){
            existingDepartment.setName(updateDepartment.getName());
        }

        if(updateDepartment.getDescription() != null){
            existingDepartment.setDescription(updateDepartment.getDescription());
        }

        return dao.save(existingDepartment);
    }

    @Override
    public String deleteById(Integer id) {
        Department existingDepartment = dao.findById(id).orElse(null);

        if(existingDepartment == null){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Departamento não encontrado"
            );
        }

        dao.deleteById(id);

        return "Departamento " + existingDepartment.getName() + " deletado com sucesso";
    }
}
