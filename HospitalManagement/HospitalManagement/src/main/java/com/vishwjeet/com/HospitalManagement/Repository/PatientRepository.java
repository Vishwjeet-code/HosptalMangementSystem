package com.vishwjeet.com.HospitalManagement.Repository;

import com.vishwjeet.com.HospitalManagement.Dto.bloodGroupCountResponseEntity;
import com.vishwjeet.com.HospitalManagement.Entity.Patient;
import com.vishwjeet.com.HospitalManagement.TypeBlood.BloodTypes;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient,Long> {
    Patient findByName(String name);

    @Query("SELECT p FROM Patient p where p.bloodgroup=?1")
    List<Patient> findBybloodGroup(@Param("bloodgroup")BloodTypes bloodGroup);

    @Query("select p from Patient p where p.birthdate > :birthdate")
    List<Patient> findByBornDate(@Param("birthdate")LocalDate birthDate);

    @Query("select new com.vishwjeet.com.HospitalManagement.Dto.bloodGroupCountResponseEntity(p.bloodgroup, " +
            "Count(p)) from Patient p group by p.bloodgroup")
//    List<Object[]> GroupByBloodGroup();
    List<bloodGroupCountResponseEntity> GroupByBloodGroupCount();

    @Query(value = "select * from patient ",nativeQuery = true)
    List<Patient> FindAllPatient();

    @Transactional
    @Modifying
    @Query("update Patient p set p.name= :name where p.id= :id")
    int UpdateNameWithId(@Param("name") String name , @Param("id") Long id);

    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments ")
    List<Patient> findAllPateintWithAppointments();
}
