package br.com.jaconiscorp.ecommerce.dao;

import br.com.jaconiscorp.ecommerce.model.Orders;
import org.springframework.data.repository.CrudRepository;

public interface OrdersDao extends CrudRepository <Orders, Integer>{
}
