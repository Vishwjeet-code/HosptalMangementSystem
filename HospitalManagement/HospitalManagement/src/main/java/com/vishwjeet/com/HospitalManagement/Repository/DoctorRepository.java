package com.vishwjeet.com.HospitalManagement.Repository;

import com.vishwjeet.com.HospitalManagement.Entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}