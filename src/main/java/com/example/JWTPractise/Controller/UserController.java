package com.example.JWTPractise.Controller;

import com.example.JWTPractise.Entity.Users;
import com.example.JWTPractise.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // CREATE USER
    @PostMapping("/add")
    public Users createUser(@RequestBody Users user){
        return userService.createUser(user);
    }

    // GET ALL USERS
    @GetMapping("/fetch")
    public List<Users> getUsers(){
        return userService.getAllUsers();
    }

    // GET USER BY ID
    @GetMapping("/{id}")
    public Users getUser(@PathVariable Long id){
        return userService.getUserById(id);
    }

    // UPDATE USER
    @PutMapping("/{id}")
    public Users updateUser(@PathVariable Long id,
                           @RequestBody Users user){

        return userService.updateUser(id,user);
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id){

        userService.deleteUser(id);

        return "User deleted";
    }
}
