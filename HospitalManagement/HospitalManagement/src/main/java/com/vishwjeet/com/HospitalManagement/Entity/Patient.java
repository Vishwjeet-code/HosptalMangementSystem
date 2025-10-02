package com.vishwjeet.com.HospitalManagement.Entity;

import com.vishwjeet.com.HospitalManagement.TypeBlood.BloodTypes;
import jakarta.persistence.*;
import lombok.Builder;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity

public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String name;

    @Column(unique = true,nullable = false)
    private String email;

    private String gender;

    private LocalDate birthdate;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private BloodTypes bloodgroup;

    @OneToOne(cascade = {CascadeType.ALL},orphanRemoval = true)
    @JoinColumn
    private  insurance insurance;

    @OneToMany(mappedBy = "patient" ,cascade = {CascadeType.ALL},orphanRemoval = true,fetch = FetchType.EAGER)
    private List<Appointment> appointments = new ArrayList<>();

    public List<Appointment> getAppointments()  {
        return appointments;
    }

    public Patient() {
    }

    public Patient(String name, String email, String gender, LocalDate birthdate, LocalDateTime createdAt, BloodTypes bloodgroup) {
        this.name = name;
        this.email = email;
        this.gender = gender;
        this.birthdate = birthdate;
        this.createdAt = createdAt;
        this.bloodgroup = bloodgroup;
    }

    public com.vishwjeet.com.HospitalManagement.Entity.insurance getInsurance() {
        return insurance;
    }

    public void setInsurance(com.vishwjeet.com.HospitalManagement.Entity.insurance insurance) {
        this.insurance = insurance;
    }

    public BloodTypes getBloodgroup() {

        return bloodgroup;
    }

    public void setBloodgroup(BloodTypes bloodgroup) {

        this.bloodgroup = bloodgroup;
    }

    public LocalDateTime getCreatedAt() {

        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {

        this.createdAt = createdAt;
    }

    public Long getId() {

        return id;
    }

    public void setId(Long id) {

        this.id = id;
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public String getEmail() {

        return email;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    public String getGender() {

        return gender;
    }

    public void setGender(String gender) {

        this.gender = gender;
    }

    public LocalDate getBirthdate() {

        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {

        this.birthdate = birthdate;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", gender='" + gender + '\'' +
                ", birthdate=" + birthdate + '\''+
                ", insurance =" + insurance +
                ", Appointment =" + appointments +
                ", bloodgroup=" + bloodgroup +
                '}';
    }
}
