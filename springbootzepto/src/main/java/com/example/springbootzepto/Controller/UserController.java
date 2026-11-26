package com.example.springbootzepto.Controller;

import com.example.springbootzepto.Entity.User;
import com.example.springbootzepto.Service.UserService;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;
    @PostMapping("/insert")
    public User insert(@RequestBody User user)
    {
        return userService.insert(user);
    }
    @PostMapping("/insertmany")
    public List<User> insermany(@RequestBody List<User> user)
    {
        return userService.insertmany(user);
    }
    @GetMapping("/fetch")
    public List<User> fetch()
    {
        return userService.fetch();
    }
    @GetMapping("/fetchbyid/{id}")
    public User fetchbyid(@PathVariable Integer id)
    {
        return userService.fetchbyid(id);
    }
    @PutMapping("/update")
    public User update(@PathVariable Integer id,@RequestBody User user)
    {
        return userService.update(id,user);
    }
    @DeleteMapping("/delete/{id}")
    public User delete(@PathVariable Integer id)
    {
        return userService.delete(id);
    }
}
