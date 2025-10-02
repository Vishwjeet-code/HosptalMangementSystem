package com.vishwjeet.com.HospitalManagement.Entity;

import jakarta.persistence.*;
import lombok.Builder;

import java.time.LocalDateTime;

@Entity
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column(name = "Appointment", nullable = false)
    private LocalDateTime appointment;

    @Column(name = "Resone", length = 500)
    private String resone;

   @ManyToOne
   @JoinColumn(nullable = false)
   private Patient patient;

   @ManyToOne(fetch = FetchType.EAGER)
   @JoinColumn(nullable = false)
   private Doctor doctor;

    public Appointment( LocalDateTime appointment, String resone) {

        this.appointment = appointment;
        this.resone = resone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getAppointment() {
        return appointment;
    }

    public void setAppointment(LocalDateTime appointment) {
        appointment = appointment;
    }

    public String getResone() {
        return resone;
    }

    public void setResone(String resone) {
        resone = resone;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + id +
                ", Appointment=" + appointment +
                ", Resone='" + resone + '\'' +
                ", doctor=" + doctor+
                '}';
    }

    public Appointment() {
    }
}
