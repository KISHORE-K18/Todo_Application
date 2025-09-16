package com.example.Todolist.Repository;

import com.example.Todolist.models.Userdetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface userRepository extends JpaRepository<Userdetails,Long> {
    Optional<Userdetails> findByEmail(String email); //here we are passing a email,with that email spring find and return the user obj
}
