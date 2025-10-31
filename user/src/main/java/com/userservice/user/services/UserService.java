package com.userservice.user.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.userservice.user.entity.User;
import com.userservice.user.repository.UserRepository;

@Service
public class UserService {


    @Autowired
    private UserRepository userRepository;


    public User addUser(User user){
    
         
       return userRepository.save(user);
    }


    public User findUser(int id){
        Optional<User> user=userRepository.findById(id);

        if (user.isPresent()) {
            return user.get();
        }
        else{
            throw new RuntimeException("User not found");
        }
    }

}
