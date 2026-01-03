package com.mine.practice.repositories;

import com.mine.practice.modals.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    User findByEmail(String email);
    User findByUserName(String username);
    List<User> findAllByOrderByRegDateAndTimeDesc();
}
