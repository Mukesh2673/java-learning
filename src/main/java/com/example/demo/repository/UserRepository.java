package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}


// Purpose:

// Handles database operations automatically.

// public interface UserRepository extends JpaRepository<User, Long>
// Meaning:

// Spring automatically provides:

// save()
// findAll()
// findById()
// deleteById()
// update()

// without writing SQL manually