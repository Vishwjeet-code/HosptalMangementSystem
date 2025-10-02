package com.vishwjeet.com.HospitalManagement.Repository;

import com.vishwjeet.com.HospitalManagement.Entity.insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<insurance, Long> {
}