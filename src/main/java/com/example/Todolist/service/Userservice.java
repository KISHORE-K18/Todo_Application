package com.example.Todolist.service;

import com.example.Todolist.Repository.userRepository;
import com.example.Todolist.models.Userdetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Userservice {
    @Autowired
    userRepository userRepo;
    public Userdetails createUser(Userdetails userdetails)
    {
        return userRepo.save(userdetails);//if it is in the db it will replace it else create new todoo
    }


}
