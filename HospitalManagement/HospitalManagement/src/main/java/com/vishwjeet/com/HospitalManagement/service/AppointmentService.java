package com.vishwjeet.com.HospitalManagement.service;

import com.vishwjeet.com.HospitalManagement.Entity.Appointment;
import com.vishwjeet.com.HospitalManagement.Entity.Doctor;
import com.vishwjeet.com.HospitalManagement.Entity.Patient;
import com.vishwjeet.com.HospitalManagement.Repository.AppointmentRepository;
import com.vishwjeet.com.HospitalManagement.Repository.DoctorRepository;
import com.vishwjeet.com.HospitalManagement.Repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private AppointmentRepository appointmentRepository;
    private PatientRepository patientRepository;
    private DoctorRepository doctorRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, PatientRepository patientRepository, DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }
//     @Transactional
//    public Appointment CreatNewAppoitment( Appointment appointment , Long patient_Id, Long Doctor_id){
//
//        Patient patient = patientRepository.findById(patient_Id).orElseThrow(() -> new RuntimeException("Patient not found"));
//        Doctor doctor = doctorRepository.findById(Doctor_id).orElseThrow(() -> new RuntimeException("Doctor not found"));
//        if(appointment.getId()!= null) throw new IllegalArgumentException("Appoitment shoul not be valid");
//        appointment.setPatient(patient);
//        appointment.setDoctor(doctor);
//        patient.getAppointments().add(appointment);
//        return appointmentRepository.save(appointment);
//
//    }
    @Transactional
    public  Appointment ReAssignAppoitmentToAnotherDoctor(Long appointment_id, Long Doctor_id){
        Doctor doctor = doctorRepository.findById(Doctor_id).orElseThrow();
        Appointment appointment = appointmentRepository.findById(appointment_id).orElseThrow();

        appointment.setDoctor(doctor);
         doctor.getAppointments().add(appointment);


        return appointment;
    }
    @Transactional
    public Appointment CReatNewAppoitment(Appointment appointment , Long pateint_id,Long Doctor_id){
        Patient patient = patientRepository.findById(pateint_id).orElseThrow();
        Doctor doctor = doctorRepository.findById(Doctor_id).orElseThrow();
        if(appointment.getId()!=null) throw  new RuntimeException("Appointment should not be valid");
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        patient.getAppointments().add(appointment);
        return  appointmentRepository.save(appointment);
    }

}
