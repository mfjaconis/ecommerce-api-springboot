package br.com.jaconiscorp.ecommerce.service;

import br.com.jaconiscorp.ecommerce.model.Orders;

import java.util.ArrayList;

public interface IOrdersService {

    ArrayList<Orders> getAll();

    Orders getById(Integer id);

    Orders create(Orders createNewOrders);

    Orders update(Integer id, Orders updateOrders);

    String delete(Integer id);
}
