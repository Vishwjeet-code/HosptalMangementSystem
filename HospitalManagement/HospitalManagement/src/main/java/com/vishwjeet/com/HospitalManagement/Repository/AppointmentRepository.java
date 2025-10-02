package com.vishwjeet.com.HospitalManagement.Repository;

import com.vishwjeet.com.HospitalManagement.Entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}