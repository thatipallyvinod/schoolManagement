package com.xSchool.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xSchool.Entity.Fee;

public interface FeeRepository extends JpaRepository<Fee, Long> { }