package com.practicSpringBoot.Practice.service.impl;

import com.practicSpringBoot.Practice.dto.ProductDto;
import com.practicSpringBoot.Practice.entity.Product;
import com.practicSpringBoot.Practice.repository.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    //create product
    public Product saveProduct(ProductDto dto){
        Product product=new Product();
        product.setName(dto.getName());
        product.setEmail(dto.getEmail());
        product.setAge(dto.getAge());
        product.setPhoneNo(dto.getPhoneNO());

        return productRepository.save(product);
    }

    //get all the products
    public List<Product> getAll(){
        return productRepository.findAll();
    }

    //get all products by id
    public Product getById(Long id){

    }

    public Product updatProduct(Product updatedProduct,Long id)
}
