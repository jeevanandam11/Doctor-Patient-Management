package com.example.doctor_patient_management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientRepo patientRepo;
    @Autowired
    private DoctorRepo doctorRepo;

    public Doctor saveDoctor(Doctor doctor){
        Doctor doc=new Doctor();
        doc.setName(doctor.getName());
        doc.setSpecialist(doctor.getSpecialist());
        doctorRepo.save(doc);
        return doc;
    }

    public Patient savePatient(Patient patient, int id){
        Doctor doc = doctorRepo.findById(id).get();
        Patient pa=new Patient();
        pa.setName(patient.getName());
        pa.setDisease(patient.getDisease());
        pa.setDoctor(doc);
        patientRepo.save(pa);
        return pa;

    }
}
