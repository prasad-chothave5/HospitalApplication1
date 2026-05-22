package com.example.hospitalApplication.controller;

import com.example.hospitalApplication.entities.Hospital;
import com.example.hospitalApplication.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospital")
public class HospitalController {


    private final HospitalService hospitalService;

    @Autowired
    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @PostMapping("/addHospital")
    public ResponseEntity<Hospital> addHospital(@RequestBody Hospital hospital) {
        Hospital saveHospital = hospitalService.addHospital(hospital) ;
        return ResponseEntity.ok(saveHospital);
    }

    @GetMapping("/getAllHospital")
    public ResponseEntity<List<Hospital>> getAllHospital() {
        List<Hospital> hosp = hospitalService.getAllHospital();
        return ResponseEntity.ok(hosp);

    }

    @GetMapping("getHospitalById/{id}")
    public ResponseEntity<Hospital> getHospitalById(@PathVariable("id") Integer id) {
        Hospital hospById = hospitalService.getHospitalById(id);
        return ResponseEntity.ok(hospById);
    }

    @DeleteMapping("/deleteHospitalById/{id}")
    public ResponseEntity<Void> deleteHospitalBYId(@PathVariable("id") Integer id) {
        hospitalService.deleteHospitalById(id);
        return ResponseEntity.ok().build();
    }



}
