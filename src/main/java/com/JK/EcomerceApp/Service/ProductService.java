package com.JK.EcomerceApp.Service;

import com.JK.EcomerceApp.Model.Product;
import com.JK.EcomerceApp.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;

    public List<Product> getAllProduct() {
        return repo.findAll();
    }
    public Product getProduct(int productId) {
        return repo.findById(productId).orElse(null);
    }
    public Product addProduct(Product p) {
        return repo.save(p);
    }public Product updateProduct(Product p) {
        return repo.save(p);
    }public void deleteProduct(int productId) {
         repo.deleteById(productId);
    }
}
