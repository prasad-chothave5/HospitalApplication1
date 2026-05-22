package com.example.hospitalApplication.service;

import com.example.hospitalApplication.entities.Hospital;
import com.example.hospitalApplication.repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalService {

    @Autowired
    HospitalRepository hospitalRepository;

    public Hospital addHospital(Hospital hospital) {
        return hospitalRepository.save(hospital);
    }

    public List<Hospital> getAllHospital() {
        return hospitalRepository.findAll();
    }

    public Hospital getHospitalById(Integer id) {
        return hospitalRepository.findById(id).orElse(null);
    }

    public void deleteHospitalById(Integer id) {
        hospitalRepository.deleteById(id);
    }
}
