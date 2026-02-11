package com.example.doctor_patient_management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PController {
    @Autowired
    private PatientService service;
    @PostMapping("/addDoctor")
    public Doctor addDoctor(@RequestBody Doctor doctor){
        return service.saveDoctor(doctor);
    }

    @PostMapping("/addPatient/{id}")
    public Patient addPatient(@RequestBody Patient patient,@PathVariable int id){
        return service.savePatient(patient,id);
    }
}
