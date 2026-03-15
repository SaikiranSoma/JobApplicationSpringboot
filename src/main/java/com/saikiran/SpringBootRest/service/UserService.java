package com.saikiran.SpringBootRest.service;

import com.saikiran.SpringBootRest.Model.User;
import com.saikiran.SpringBootRest.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

        @Autowired
        private UserRepo repo;
        private BCryptPasswordEncoder encoder= new BCryptPasswordEncoder(12);
        public User saveuser(User user){
            user.setPassword(encoder.encode(user.getPassword()));
            System.out.println(user.getPassword());
            return repo.save(user);
        }
}
