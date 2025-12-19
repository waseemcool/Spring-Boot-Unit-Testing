package com.kss.learn.springbootunittesting.service;

import com.kss.learn.springbootunittesting.entity.Product;
import com.kss.learn.springbootunittesting.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepo productRepo;

    @Autowired
    public ProductService(ProductRepo productRepo) {
        System.out.println("ProductService Created");
        this.productRepo = productRepo;
    }

    public Product getProductById(Integer id) {
        System.out.println("getProductById Method");
        return productRepo.findById(id).get();
    }

    public Product addProduct(Product product) {
        System.out.println("addProduct Method");
        //Product addedProduct = productRepo.save(product);
        //return addedProduct;
        boolean productNameValidation = validateProductName(product.getName());
        if(productNameValidation){
            Product addedProduct = productRepo.save(product);
            return addedProduct;
        }else {
            throw new RuntimeException("Product Name is Invalid");
        }
    }

    public void deleteProductById(Integer id) {
        System.out.println("deleteProductById Method");
        productRepo.deleteById(id);
    }

    private boolean validateProductName(String name){
        return name != null && !name.isEmpty();
    }
}