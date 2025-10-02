package com.vishwjeet.com.HospitalManagement.Entity;

import jakarta.persistence.*;
import lombok.Builder;

import java.util.HashSet;
import java.util.Set;

@Entity

public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true,length = 100)
    private String name;

    @OneToOne
    private Doctor HeadDoctor;

    @ManyToMany
    private Set<Doctor>Doctors = new HashSet<>();

    public Department( Set<Doctor> doctors, Doctor headDoctor, String name) {
        Doctors = doctors;
        HeadDoctor = headDoctor;
        this.name = name;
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

    public Doctor getHeadDoctor() {
        return HeadDoctor;
    }

    public void setHeadDoctor(Doctor headDoctor) {
        HeadDoctor = headDoctor;
    }

    public Set<Doctor> getDoctors() {
        return Doctors;
    }

    public void setDoctors(Set<Doctor> doctors) {
        Doctors = doctors;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", HeadDoctor=" + HeadDoctor +
                ", Doctors=" + Doctors +
                '}';
    }

    public Department() {
    }
}
