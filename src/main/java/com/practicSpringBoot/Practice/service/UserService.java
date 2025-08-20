package com.practicSpringBoot.Practice.service;

import com.practicSpringBoot.Practice.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    //create a user
    User createUser(User user);

    //get all user
    List<User> getAllUsers();

    //get all user by id
     User userById(Long id);

    //find by username
    List<User> findByUser(String name);

    //find by phoneno
    List<User> findByPhoneno(String phoneno);

    //update user
    User updateUserById(User updatedUser,Long id);

    //delete user
    User deleteUserById(Long id);

}
