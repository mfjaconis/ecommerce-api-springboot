package br.com.jaconiscorp.ecommerce.service;

import br.com.jaconiscorp.ecommerce.model.Customer;

import java.util.ArrayList;
import java.util.UUID;

public interface ICustomerService {
    public ArrayList<Customer> getAll();
    public Customer getById(UUID id);
    public Customer create(Customer createNewCustomer);
    public Customer update(Integer id, Customer updateDepartment);
    public String deleteById(Integer id);
}
