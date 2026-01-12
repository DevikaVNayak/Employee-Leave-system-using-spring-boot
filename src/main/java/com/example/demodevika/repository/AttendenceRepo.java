package com.example.demodevika.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demodevika.entity.Attendence;

public interface AttendenceRepo extends JpaRepository<Attendence, Long> {

	 // active data
    List<Attendence> findByDeletedFalse();

    // deleted data
    List<Attendence> findByDeletedTrue();

    // all data (active + deleted)
    List<Attendence> findAll();
}
