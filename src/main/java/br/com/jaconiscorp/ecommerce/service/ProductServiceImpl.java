package br.com.jaconiscorp.ecommerce.service;

import br.com.jaconiscorp.ecommerce.dao.DepartmentDao;
import br.com.jaconiscorp.ecommerce.dao.ProductDao;
import br.com.jaconiscorp.ecommerce.model.Customer;
import br.com.jaconiscorp.ecommerce.model.Department;
import br.com.jaconiscorp.ecommerce.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;

@Service
public class ProductServiceImpl implements IProductService{

    @Autowired
    private ProductDao dao;

    @Autowired
    private DepartmentDao departmentDao;

    @Override
    public ArrayList<Product> getAll()  {
        return (ArrayList<Product>)dao.findAll();
    }

    @Override
    public Product getById(Integer id) {
        Product existingProductById = dao.findById(id).orElse(null);

        if(existingProductById == null){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Nenhum Produto encontrado com esse id"
            );
        }

        return existingProductById;
    }

    @Override
    public Product create(Product createNewProduct) {

        if(createNewProduct.getName() == null || createNewProduct.getName().isBlank()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nome é obrigatório"
            );
        }

        if(createNewProduct.getDepartment() == null ||
                createNewProduct.getDepartment().getId() == null){

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Id do departamento é obrigatório"
            );
        }

        Department department = departmentDao
                .findById(createNewProduct.getDepartment().getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Departamento não encontrado"
                ));

        createNewProduct.setDepartment(department);

        return dao.save(createNewProduct);
    }

    @Override
    public Product update(Integer id, Product updateProduct) {
        Product existingProduct = dao.findById(id).orElse(null);

        if(existingProduct == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhum Produto encontrado");
        }

        if(updateProduct.getName() != null){
            existingProduct.setName(updateProduct.getName());
        }

        if(updateProduct.getDescription() != null){
            existingProduct.setDescription(updateProduct.getDescription());
        }

        if(updateProduct.getPrice() != null){
            existingProduct.setPrice(updateProduct.getPrice());
        }

        if(updateProduct.getStock() != null){
            existingProduct.setStock(updateProduct.getStock());
        }

        if(updateProduct.getPhotoLink() != null){
            existingProduct.setPhotoLink(updateProduct.getPhotoLink());
        }

        if(updateProduct.getDepartment() != null){
            existingProduct.setDepartment(updateProduct.getDepartment());
        }

        return dao.save(existingProduct);
    }

    @Override
    public String delete(Integer id) {
        Product existingProduct = dao.findById(id).orElse(null);

        if (existingProduct == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Produto não encontrado"
            );
        }

        dao.deleteById(id);

        return "Produto " + existingProduct.getName() + " deletado com sucesso";
    }
}
