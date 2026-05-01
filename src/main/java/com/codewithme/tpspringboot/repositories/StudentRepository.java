package com.codewithme.tpspringboot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codewithme.tpspringboot.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
