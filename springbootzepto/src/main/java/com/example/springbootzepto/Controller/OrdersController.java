package com.example.springbootzepto.Controller;

import com.example.springbootzepto.Entity.Orders;
import com.example.springbootzepto.Entity.Product;
import com.example.springbootzepto.Service.OrdersService;
import org.aspectj.weaver.ast.Or;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrdersController {
    @Autowired
    OrdersService ordersService;
    @PostMapping("/insert")
    public Orders insert(@RequestBody Orders orders)
    {
        return ordersService.insert(orders);
    }
    @PostMapping("/insertmany")
    public List<Orders> insert(@RequestBody List<Orders> orders)
    {
        return ordersService.insertmany(orders);
    }
    @GetMapping("/fetch")
    public List<Orders> fetch()
    {
        return ordersService.fetch();
    }
    @GetMapping("/fetchbyid/{id}")
    public Orders fetchbyid(@PathVariable Integer id)
    {
        return ordersService.fetchbyid(id);
    }
    @PutMapping("/update/{id}")
    public Orders update(@PathVariable Integer id,@RequestBody Orders orders)
    {
        return ordersService.update(id,orders);
    }
    @DeleteMapping("/delete/{id}")
    public Orders delete(@PathVariable Integer id)
    {
        return ordersService.delete(id);
    }
}
