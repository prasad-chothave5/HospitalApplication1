package com.example.hospitalApplication.repository;

import com.example.hospitalApplication.entities.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HospitalRepository extends JpaRepository<Hospital, Integer> {
}
