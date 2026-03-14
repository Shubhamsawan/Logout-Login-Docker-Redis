package com.example.JWTPractise.Service;

import com.example.JWTPractise.Entity.Users;
import com.example.JWTPractise.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // CREATE USER
    public Users createUser(Users user){

        String encryptedPassword = passwordEncoder.encode(user.getPassword());

        user.setPassword(encryptedPassword);

        return userRepository.save(user);
    }

    // GET ALL USERS
    public List<Users> getAllUsers(){
        return userRepository.findAll();
    }

    // GET USER BY ID
    public Users getUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // UPDATE USER
    public Users updateUser(Long id, Users updatedUser){

        Users user = getUserById(id);

        user.setUsername(updatedUser.getUsername());
        user.setEmail(updatedUser.getEmail());

        if(updatedUser.getPassword()!=null){
            user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        }

        return userRepository.save(user);
    }

    // DELETE USER
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

}
