package com.practicSpringBoot.Practice.controller;

import com.practicSpringBoot.Practice.entity.User;
import com.practicSpringBoot.Practice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> create(@RequestBody User user){
        User user1=userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll(){
      List<User> users= userService.getAllUsers();
      return ResponseEntity.ok(users);
    }

    @PostMapping("/search")
    public ResponseEntity<String> searchUsers(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String phoneno){

        if(name!=null) {
            List<User> userName = userService.findByUser(name);
            return ResponseEntity.ok(name);
        }
        if(phoneno!=null){
            List<User> phoneNo=userService.findByPhoneno(phoneno);
            return ResponseEntity.ok(phoneno);

        }
        return null;
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id){
       User user= userService.userById(id);
       return ResponseEntity.ok(user);

    }
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@RequestBody User updatedUser, @PathVariable Long id){
        User userUpdated = userService.updateUserById(updatedUser, id);
        return ResponseEntity.status(HttpStatus.FOUND).body(userUpdated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        User deleteUser=userService.deleteUserById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("User is successfully deleted: "+id);
    }
}
