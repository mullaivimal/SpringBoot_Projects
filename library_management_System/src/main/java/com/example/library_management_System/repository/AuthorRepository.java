package com.example.library_management_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.library_management_System.entity.Author;

public interface AuthorRepository extends JpaRepository<Author, Long>{

}
