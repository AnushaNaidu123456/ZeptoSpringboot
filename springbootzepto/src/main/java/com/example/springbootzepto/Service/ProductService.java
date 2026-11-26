package com.example.springbootzepto.Service;

import com.example.springbootzepto.Entity.Product;
import com.example.springbootzepto.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepo productRepo;
    public Product insert(Product product)
    {
        return productRepo.save(product);
    }
    public List<Product> insertmany(List<Product> product)
    {
        return productRepo.saveAll(product);
    }
    public List<Product> fetch()
    {
        return productRepo.findAll();
    }
    public Product fetchbyid(Integer id)
    {
        return productRepo.findById(id).orElse(null);
    }
    public Product update(Integer id,Product product)
    {
        Product product1=productRepo.findById(id).orElse(null);
        if(product1!=null)
        {
            product1.setPcategory(product.getPcategory());
            product1.setPname(product.getPname());
            product1.setPrice(product.getPrice());
            return productRepo.save(product);
        }
        return null;
    }
    public Product delete(Integer id)
    {
        if(productRepo.existsById(id))
        {
            productRepo.deleteById(id);
            return null;
        }
        return null;
    }
}
