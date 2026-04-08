package br.com.jaconiscorp.ecommerce.dao;

import br.com.jaconiscorp.ecommerce.model.Customer;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;


public interface CustomerDao extends CrudRepository<Customer, UUID> {

}
