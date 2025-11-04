package com.laboratory.laboratory.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.laboratory.laboratory.model.User;
import com.laboratory.laboratory.repository.UserInterface;

import jakarta.annotation.PostConstruct;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserInterface userInterface;

    @Override
    public User createUser(User user) {
        return userInterface.save(user);
    }

    @Override
     public User updateUser(Long id, User user) {
        if(userInterface.existsById(id)){
            user.setId(id);
            return userInterface.save(user);
        }
        else {
            return null;
        }
    }

    @Override
    public void deleteUserById(Long id) {
        if(userInterface.existsById(id)){
            userInterface.deleteById(id);
        }
    }

     @Override
    public List<User> getAllUsers(){
        return userInterface.findAll();
    }

    @Override
    public Optional<User> findUserById(Long id) {
        return userInterface.findById(id);
    }

    @PostConstruct
    public void init(){
        User user1 = new User();
        user1.setRut("12345678-9");
        user1.setNombre("Diomar");
        user1.setRol("Medico");
        user1.setDepartamento("Cardiología");

        User user2 = new User();
        user2.setRut("26345867-9");
        user2.setNombre("Evelyn");
        user2.setRol("Enfermera");
        user2.setDepartamento("Enfermería");

        User user3 = new User();
        user3.setRut("27345767-8");
        user3.setNombre("Sabrina");
        user3.setRol("Enfermera");
        user3.setDepartamento("Enfermería");

        userInterface.saveAll(List.of(user1, user2, user3));
    }
}
