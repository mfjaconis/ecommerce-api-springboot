package br.com.jaconiscorp.ecommerce.service;

import br.com.jaconiscorp.ecommerce.dao.CustomerDao;
import br.com.jaconiscorp.ecommerce.dao.OrdersDao;
import br.com.jaconiscorp.ecommerce.dao.ProductDao;
import br.com.jaconiscorp.ecommerce.model.Customer;
import br.com.jaconiscorp.ecommerce.model.OrderedItem;
import br.com.jaconiscorp.ecommerce.model.Orders;
import br.com.jaconiscorp.ecommerce.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrdersServiceImpl implements IOrdersService {

    @Autowired
    private OrdersDao dao;

    @Autowired
    private CustomerDao customerDao;

    @Autowired
    private ProductDao productDao;

    @Override
    public ArrayList<Orders> getAll() {
        return (ArrayList<Orders>) dao.findAll();
    }

    @Override
    public Orders getById(Integer id) {
        Orders existingOrdersById = dao.findById(id).orElse(null);

        if (existingOrdersById == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Nenhum Pedido encontrado com esse id"
            );
        }
        return existingOrdersById;
    }

    @Override
    @Transactional
    public Orders create(Orders createNewOrders) {
        if (createNewOrders.getStatus() == null || createNewOrders.getStatus().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status é obrigatório"
            );
        }

        if (createNewOrders.getCustomer() == null || createNewOrders.getCustomer().getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cliente é obrigatório"
            );
        }

        Customer customer = customerDao.findById(createNewOrders.getCustomer().getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cliente não encontrado"
                ));

        List<OrderedItem> requestItems = createNewOrders.getItems();
        if (requestItems == null || requestItems.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Pedido deve ter ao menos um item"
            );
        }

        double discount = createNewOrders.getDiscount() != null ? createNewOrders.getDiscount() : 0.0;
        if (discount < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Desconto não pode ser negativo"
            );
        }

        Orders order = new Orders();
        order.setStatus(createNewOrders.getStatus());
        order.setOrderDate(
                createNewOrders.getOrderDate() != null
                        ? createNewOrders.getOrderDate()
                        : LocalDate.now()
        );
        order.setCustomer(customer);

        double grossValue = 0.0;

        for (OrderedItem itemRequest : requestItems) {
            if (itemRequest.getProduct() == null || itemRequest.getProduct().getId() == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Cada item deve informar o id do produto"
                );
            }

            if (itemRequest.getAmount() == null || itemRequest.getAmount() <= 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Quantidade do item deve ser maior que zero"
                );
            }

            Product product = productDao.findById(itemRequest.getProduct().getId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Produto não encontrado: " + itemRequest.getProduct().getId()
                    ));

            int stock = product.getStock() != null ? product.getStock() : 0;
            if (stock < itemRequest.getAmount()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Estoque insuficiente para o produto: " + product.getName()
                );
            }

            double unitPrice = product.getPrice() != null ? product.getPrice() : 0.0;
            double finalPrice = unitPrice * itemRequest.getAmount();

            OrderedItem item = new OrderedItem();
            item.setAmount(itemRequest.getAmount());
            item.setUnitPrice(unitPrice);
            item.setFinalPrice(finalPrice);
            item.setProduct(product);
            order.addItem(item);

            product.setStock(stock - itemRequest.getAmount());
            productDao.save(product);

            grossValue += finalPrice;
        }

        if (discount > grossValue) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Desconto não pode ser maior que o valor bruto"
            );
        }

        order.setGrossValue(grossValue);
        order.setDiscount(discount);
        order.setNetValue(grossValue - discount);

        return dao.save(order);
    }

    @Override
    @Transactional
    public Orders update(Integer id, Orders updateOrders) {
        Orders existingOrders = dao.findById(id).orElse(null);

        if (existingOrders == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Nenhum Pedido encontrado"
            );
        }

        if (updateOrders.getStatus() != null) {
            existingOrders.setStatus(updateOrders.getStatus());
        }

        if (updateOrders.getOrderDate() != null) {
            existingOrders.setOrderDate(updateOrders.getOrderDate());
        }

        if (updateOrders.getDiscount() != null) {
            double discount = updateOrders.getDiscount();
            double gross = existingOrders.getGrossValue() != null ? existingOrders.getGrossValue() : 0.0;

            if (discount < 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Desconto não pode ser negativo"
                );
            }
            if (discount > gross) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Desconto não pode ser maior que o valor bruto"
                );
            }

            existingOrders.setDiscount(discount);
            existingOrders.setNetValue(gross - discount);
        }

        return dao.save(existingOrders);
    }

    @Override
    @Transactional
    public String delete(Integer id) {
        Orders existingOrders = dao.findById(id).orElse(null);

        if (existingOrders == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Pedido não encontrado"
            );
        }

        if (existingOrders.getItems() != null) {
            for (OrderedItem item : existingOrders.getItems()) {
                Product product = item.getProduct();
                if (product != null && item.getAmount() != null) {
                    int stock = product.getStock() != null ? product.getStock() : 0;
                    product.setStock(stock + item.getAmount());
                    productDao.save(product);
                }
            }
        }

        dao.deleteById(id);

        return "Pedido " + existingOrders.getId() + " deletado com sucesso";
    }
}
