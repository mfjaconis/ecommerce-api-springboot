package br.com.jaconiscorp.ecommerce.dao;

import br.com.jaconiscorp.ecommerce.model.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductDao extends CrudRepository <Product, Integer>{
}
