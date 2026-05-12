package com.jwt.example.services;

import com.jwt.example.models.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private List<User> store=new ArrayList<>();

    public UserService() {
        store.add(new User(UUID.randomUUID().toString() , "Satish Dadas" , "abc@gmail.com"));
        store.add(new User(UUID.randomUUID().toString() , "Ashok Dadas" , "bcd@gmail.com"));
        store.add(new User(UUID.randomUUID().toString() , "Snehal " , "gfh@gmail.com"));
        store.add(new User(UUID.randomUUID().toString() , "Swati Dadas" , "lmn@gmail.com"));
    }

    public List<User> getUser(){
        return this.store;
    }
}
