package com.example.springbootzepto.Controller;

import com.example.springbootzepto.Entity.Product;
import com.example.springbootzepto.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    ProductService productService;
    @PostMapping("/insert")
    public Product insert(@RequestBody Product product)
    {
        return productService.insert(product);
    }
    @PostMapping("/insertmany")
    public List<Product> insert(@RequestBody List<Product> product)
    {
        return productService.insertmany(product);
    }
    @GetMapping("/fetch")
    public List<Product> fetch()
    {
        return productService.fetch();
    }
    @GetMapping("/fetchbyid/{id}")
    public Product fetchbyid(@PathVariable Integer id)
    {
        return productService.fetchbyid(id);
    }
    @PutMapping("/update/{id}")
    public Product update(@PathVariable Integer id,@RequestBody Product product)
    {
        return productService.update(id,product);
    }
    @DeleteMapping("/delete/{id}")
    public Product delete(@PathVariable Integer id)
    {
        return productService.delete(id);
    }
}
