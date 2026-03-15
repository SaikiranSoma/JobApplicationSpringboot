package com.saikiran.SpringBootRest.Repo;

import com.saikiran.SpringBootRest.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {
            User findByUsername(String username);
}
