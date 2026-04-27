package com.crud1.serviceimpl;

import com.crud1.entity.Usersignup;
import com.crud1.repo.UserRepo;
import com.crud1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;


    @Override
    public Usersignup singup(Usersignup user) {

        user.setFirstName(user.getFirstName());
        user.setLastName(user.getLastName());
        user.setEmail(user.getEmail());
        user.setPassword(user.getPassword());
        user.setNumber(user.getNumber());

        userRepo.save(user);
        return user;
    }

    @Override
    public List<Usersignup> getAllUser() {

//        return userRepo.findAll();

        List<Usersignup> usersignups = userRepo.findAll();
        return usersignups;
    }

    public Usersignup update(Usersignup usersignup){
        Usersignup user =  new Usersignup();
        user.setFirstName(user.getFirstName());
        user.setLastName(user.getLastName());
        user.setEmail(user.getEmail());
        user.setPassword(user.getPassword());

        userRepo.save(user);
        return user;
    }
}
