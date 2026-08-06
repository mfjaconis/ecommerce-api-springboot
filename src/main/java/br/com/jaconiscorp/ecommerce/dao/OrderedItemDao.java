package br.com.jaconiscorp.ecommerce.dao;

import br.com.jaconiscorp.ecommerce.model.OrderedItem;
import org.springframework.data.repository.CrudRepository;

public interface OrderedItemDao extends CrudRepository<OrderedItem, Integer> {
}
