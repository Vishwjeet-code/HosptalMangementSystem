package com.vishwjeet.com.HospitalManagement.Entity;

import jakarta.persistence.*;
import lombok.Builder;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Entity

public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column( length = 50)
    private String specialization;

    @Column(nullable = false, unique = true,length = 100)
    private  String email;

    @ManyToMany(mappedBy = "Doctors")
    private Set<Department> departments= new HashSet<>();

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Appointment>appointments = new ArrayList<>();


    public Doctor( String name, String specialization, String email) {
        this.name = name;
        this.specialization = specialization;
        this.email = email;
    }


    public List<Appointment> getAppointments() {
        return appointments;
    }

    public Set<Department> getDepartments() {
        return departments;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDepartments(Set<Department> departments) {
        this.departments = departments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Doctor() {
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", specialization='" + specialization + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

}
