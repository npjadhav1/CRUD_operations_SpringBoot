package com.example.CRUD_Backend.repository;

import com.example.CRUD_Backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long>
{

}
