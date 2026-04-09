package br.com.jaconiscorp.ecommerce.service;

import br.com.jaconiscorp.ecommerce.model.Product;

import java.util.ArrayList;

public interface IProductService {

    public ArrayList<Product> getAll();
    public Product getById(Integer id);
    public Product create (Product createNewProduct);
    public Product update (Integer id, Product updateProduct);
    public String delete(Integer id);

}
