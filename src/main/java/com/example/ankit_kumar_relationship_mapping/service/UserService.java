package com.example.ankit_kumar_relationship_mapping.service;

import com.example.ankit_kumar_relationship_mapping.Repository.UserRepository;
import com.example.ankit_kumar_relationship_mapping.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository repository;

    public   boolean registerUser(User user){
            if(user!=null) {
                repository.save(user);

                return true;
            }
            return  false;

    }
}
