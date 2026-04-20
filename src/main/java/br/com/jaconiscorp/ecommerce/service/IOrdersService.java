package br.com.jaconiscorp.ecommerce.service;

import br.com.jaconiscorp.ecommerce.model.Orders;
import br.com.jaconiscorp.ecommerce.model.Product;

import java.util.ArrayList;

public interface IOrdersService {

    public ArrayList<Orders> getAll();
    public Orders getById(Integer id);
    public Orders create (Orders createNewOrders);
    public Orders update (Integer id, Orders updateOrders);
    public String delete(Integer id);

}
