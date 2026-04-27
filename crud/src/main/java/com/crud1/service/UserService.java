package com.crud1.service;


import com.crud1.entity.Usersignup;

import java.util.List;

public interface UserService {
    Usersignup singup(Usersignup user);

    List<Usersignup> getAllUser();

    Usersignup update(Usersignup user);
}
