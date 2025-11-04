package com.laboratory.laboratory.controller;

import com.laboratory.laboratory.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.web.bind.annotation.*;
import com.laboratory.laboratory.service.UserService;
import org.springframework.hateoas.EntityModel;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
// import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
// import org.springframework.hateoas.CollectionModel;


// import java.util.List;
// import java.util.Optional;
// import java.util.stream.Collectors;

// import org.slf4j.LoggerFactory;

// import org.slf4j.Logger;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public EntityModel<User>createUser(@RequestBody User user) {
        User createdUser = userService.createUser(user);
        return EntityModel.of(createdUser);
    }

    @GetMapping
     public CollectionModel<EntityModel<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        List<EntityModel<User>> userResources = users.stream()
                .map(EntityModel::of)
                .collect(Collectors.toList());

        return CollectionModel.of(userResources);
        }

     @PutMapping("/{id}")
     public EntityModel<User>updateUser(@PathVariable Long id, @RequestBody User user) {
        Optional<User> existingUser = userService.findUserById(id);
         if (existingUser.isPresent()) {
             User updatedUser = userService.updateUser(id, user);
             return EntityModel.of(updatedUser);
         }
         return null;
     }

     @DeleteMapping("/{id}")
     public EntityModel<String> deleteUser(@PathVariable Long id) {
         userService.deleteUserById(id);
        return null;
    }
}
