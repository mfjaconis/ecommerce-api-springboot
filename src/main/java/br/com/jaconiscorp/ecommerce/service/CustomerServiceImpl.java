package br.com.jaconiscorp.ecommerce.service;

import br.com.jaconiscorp.ecommerce.dao.CustomerDao;
import br.com.jaconiscorp.ecommerce.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.UUID;

@Service
public class CustomerServiceImpl implements ICustomerService{
    @Autowired
    private CustomerDao dao;

    @Override
    public ArrayList<Customer> getAll() {
        return (ArrayList<Customer>)dao.findAll();
    }

    @Override
    public Customer getById(UUID id) {
        Customer existingCostumerById = dao.findById(id).orElse(null);

        if(existingCostumerById == null){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Nenhum Cliente encontrado com esse id"
            );
        }

        return existingCostumerById;
    }

    @Override
    public Customer create(Customer createNewCustomer) {
        if(createNewCustomer.getName() == null || createNewCustomer.getName().isBlank()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nome é obrigatório"
            );
        }

        if(createNewCustomer.getDocument() == null || createNewCustomer.getDocument().isBlank()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Documento é obrigatório"
            );
        }

        if(createNewCustomer.getEmail() == null || createNewCustomer.getEmail().isBlank()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email é obrigatório"
            );
        }

        if(createNewCustomer.getPassword() == null || createNewCustomer.getPassword().isBlank()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Password é obrigatório"
            );
        }


        return dao.save(createNewCustomer);
    }

    @Override
    public Customer update(Integer id, Customer updateDepartment) {
        return null;
    }

    @Override
    public String deleteById(Integer id) {
        return "";
    }

}
