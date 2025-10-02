package com.vishwjeet.com.HospitalManagement.service;


import com.vishwjeet.com.HospitalManagement.Entity.Patient;
import com.vishwjeet.com.HospitalManagement.Entity.insurance;
import com.vishwjeet.com.HospitalManagement.Repository.InsuranceRepository;
import com.vishwjeet.com.HospitalManagement.Repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class InsurenceService {

    private InsuranceRepository insuranceRepository;
    private PatientRepository patientRepository;

    public InsurenceService(InsuranceRepository insuranceRepository, PatientRepository patientRepository) {
        this.insuranceRepository = insuranceRepository;
        this.patientRepository = patientRepository;
    }

    @Transactional
    public Patient AssignInsurenceIntoPateint(insurance insurance, Long patient_Id){
        Patient patient = patientRepository.findById(patient_Id).orElseThrow(()
                ->new EntityNotFoundException("their is no Patient by this id "+ patient_Id));
        patient.setInsurance(insurance);
        insurance.setPatient(patient);

        return patient;

    }
    @Transactional
    public  Patient disaccociateInsurenceFromPatient(Long patient_id){
        Patient patient = patientRepository.findById(patient_id).orElseThrow();
        patient.setInsurance(null);
        return patient;
    }
}
