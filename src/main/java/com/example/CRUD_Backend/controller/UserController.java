package com.example.CRUD_Backend.controller;

import com.example.CRUD_Backend.exception.UserNotFoundException;
import com.example.CRUD_Backend.model.User;
import com.example.CRUD_Backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:3000")
public class UserController<newUser>
{
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/user")
    User newUser(@RequestBody User newUser)
    {
        return userRepository.save(newUser);
    }

    @GetMapping("/users")
    List<User> getAllUsers()
    {
        return userRepository.findAll();
    }

    @GetMapping("/user/{id}")
    User getUserById(@PathVariable Long id){
        return userRepository.findById(id)
                .orElseThrow(()->new UserNotFoundException(id));
    }

//    @PutMapping("/user/{id}")
//    User updateUser(ResponseBody User newUser,@PathVariable Long id)
//    {
//        return userRepository.findById(id)
//                .map(user -> {
//                    user.setUsername(newUser.getUsername());
//                    user.setName(newUser.getUsername());
//                    user.setEmail(newUser.getUsername());
//                    return userRepository.save(user);
//
//                }).orElseThrow(()-> new UserNotFoundException(id));
//    }

    @DeleteMapping("/user/{id}")
    String deletUeser(@PathVariable Long id)
    {
        if(!userRepository.existsById(id))
        {
            throw new UserNotFoundException(id);
        }
        userRepository.deleteById(id);
        return "User with id "+id+"has been deleted sucess.";
    }
}
