package br.com.jaconiscorp.ecommerce.service;

import br.com.jaconiscorp.ecommerce.dao.OrdersDao;
import br.com.jaconiscorp.ecommerce.model.Orders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;

@Service
public class OrdersServiceImpl implements IOrdersService {

    @Autowired
    private OrdersDao dao;

    @Override
    public ArrayList<Orders> getAll() {
        return (ArrayList<Orders>)dao.findAll();
    }

    @Override
    public Orders getById(Integer id) {
        Orders existingOrdersById = dao.findById(id).orElse(null);

        if(existingOrdersById == null){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Nenhum Pedido encontrado com esse id"
            );
        }
        return existingOrdersById;
    }

    @Override
    public Orders create(Orders createNewOrders) {
        if(createNewOrders.getStatus() == null || createNewOrders.getStatus().isBlank()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status é obrigatório"
            );
        }

        return dao.save(createNewOrders);
    }

    @Override
    public Orders update(Integer id, Orders updateOrders) {
        Orders existingOrders = dao.findById(id).orElse(null);

        if(existingOrders == null){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Nenhum Pedido encontrado"
            );
        }

        if(updateOrders.getStatus() != null){
            existingOrders.setStatus(updateOrders.getStatus());
        }

        if(updateOrders.getOrderDate() != null){
            existingOrders.setOrderDate(updateOrders.getOrderDate());
        }

        if(updateOrders.getGrossValue() != null){
            existingOrders.setGrossValue(updateOrders.getGrossValue());
        }

        if(updateOrders.getNetValue() != null){
            existingOrders.setNetValue(updateOrders.getNetValue());
        }

        if(updateOrders.getDiscount() != null){
            existingOrders.setDiscount(updateOrders.getDiscount());
        }

        if(updateOrders.getCustomer() != null){
            existingOrders.setCustomer(updateOrders.getCustomer());
        }

        return dao.save(existingOrders);
    }

    @Override
    public String delete(Integer id) {
        Orders existingOrders = dao.findById(id).orElse(null);

        if (existingOrders == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Pedido não encontrado"
            );
        }

        dao.deleteById(id);

        return "Pedido " + existingOrders.getId() + " deletado com sucesso";
    }
}
