package com.vishwjeet.com.HospitalManagement.service;

import com.vishwjeet.com.HospitalManagement.Entity.Appointment;
import com.vishwjeet.com.HospitalManagement.Entity.Patient;
import com.vishwjeet.com.HospitalManagement.Repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class PatientService {
    PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }
    @Transactional
    public Patient getById(Long id ){
         Patient p1 =repository.findById(id).orElseThrow();
    return  p1;
    }
    @Transactional
public Patient SetPatient(Patient patient){
        Patient newPatient = repository.save(patient);
        return newPatient;
}
@Transactional
    public Patient DeletePateint(Long patient_id){
        Patient patient = repository.findById(patient_id).orElseThrow();
    repository.delete(patient);
    return patient;

}

}
