package com.xSchool.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xSchool.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> { }
