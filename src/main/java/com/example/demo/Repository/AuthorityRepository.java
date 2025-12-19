package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Authority;

public interface AuthorityRepository extends JpaRepository<Authority, Long> 
{
  List<Authority> findByUsername(String username);
  
}
