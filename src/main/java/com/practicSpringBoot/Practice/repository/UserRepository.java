package com.practicSpringBoot.Practice.repository;

import com.practicSpringBoot.Practice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Long> {
    List<User> findByUsername(String name);
    List<User> findByPhoneno(String phoneno);
}
