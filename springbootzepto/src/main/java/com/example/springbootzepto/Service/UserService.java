package com.example.springbootzepto.Service;

import com.example.springbootzepto.Entity.User;
import com.example.springbootzepto.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;
    public User insert(User user)
    {
        return userRepo.save(user);

    }
    public List<User> insertmany(List<User> user)
    {
        return userRepo.saveAll(user);
    }
    public List<User> fetch()
    {
        return userRepo.findAll();
    }
    public User fetchbyid(Integer id)
    {
        return userRepo.findById(id).orElse(null);
    }
    public User update(Integer id,User user)
    {
        User user1 =userRepo.findById(id).orElse(null);
        if(user1 != null)
        {
         user1.setUseraddress(user.getUseraddress());
         user1.setUsername(user.getUsername());
         user1.setUserphone(user.getUserphone());
         return userRepo.save(user);
        }
        return  null;
    }
    public User delete(Integer id)
    {
        if(userRepo.existsById(id))
        {
            userRepo.deleteById(id);
            return null;
        }
        return null;
    }
}
