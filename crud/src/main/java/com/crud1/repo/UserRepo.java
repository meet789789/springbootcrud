package com.crud1.repo;

import com.crud1.entity.Usersignup;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<Usersignup,Integer> {
}
