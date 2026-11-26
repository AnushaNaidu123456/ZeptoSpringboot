package com.example.springbootzepto.Service;

import com.example.springbootzepto.Entity.Orders;
import com.example.springbootzepto.Entity.Product;
import com.example.springbootzepto.Repo.OrdersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdersService {
    @Autowired
    OrdersRepo ordersRepo;
    public Orders insert(Orders orders)
    {
        return ordersRepo.save(orders);
    }
    public List<Orders> insertmany(List<Orders> orders)
    {
        return ordersRepo.saveAll(orders);
    }
    public List<Orders> fetch()
    {
        return ordersRepo.findAll();
    }
    public Orders fetchbyid(Integer id)
    {
        return ordersRepo.findById(id).orElse(null);
    }
    public Orders update(Integer id,Orders orders)
    {
        Orders orders1=ordersRepo.findById(id).orElse(null);
        if(orders1!=null)
        {
            orders1.setOrderstatus(orders.getOrderstatus());
            orders1.setQuantity(orders.getQuantity());
            return ordersRepo.save(orders);
        }
        return null;
    }
    public Orders delete(Integer id)
    {
        if(ordersRepo.existsById(id))
        {
            ordersRepo.deleteById(id);
            return null;
        }
        return null;
    }
}
