package com.practicSpringBoot.Practice.service.impl;

import com.practicSpringBoot.Practice.entity.User;
import com.practicSpringBoot.Practice.exception.ResourceNotFoundException;
import com.practicSpringBoot.Practice.repository.UserRepository;
import com.practicSpringBoot.Practice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;


    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User userById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("user id is not found: "+id));
    }

    @Override
    public List<User> findByUser(String name) {
        return userRepository.findByUsername(name);
    }

    @Override
    public List<User> findByPhoneno(String phoneno) {
        return userRepository.findByPhoneno(phoneno);
    }

    @Override
    public User updateUserById(User updatedUser, Long id) {

        User existingUser=userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("user not found with that id: "+id));

        existingUser.setUsername(updatedUser.getUsername());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPhoneno(updatedUser.getPhoneno());

        return userRepository.save(existingUser);
    }

    @Override
    public User deleteUserById(Long id) {
        userRepository.deleteById(id);
        return null;


    }

}
