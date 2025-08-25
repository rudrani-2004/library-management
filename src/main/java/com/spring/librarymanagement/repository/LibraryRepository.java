package com.spring.librarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.librarymanagement.entity.Library;

public interface LibraryRepository extends JpaRepository<Library, Long>{

}
