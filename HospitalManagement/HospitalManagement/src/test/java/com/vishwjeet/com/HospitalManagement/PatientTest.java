package com.vishwjeet.com.HospitalManagement;

import com.vishwjeet.com.HospitalManagement.Dto.bloodGroupCountResponseEntity;
import com.vishwjeet.com.HospitalManagement.Entity.Patient;
import com.vishwjeet.com.HospitalManagement.Repository.PatientRepository;
import com.vishwjeet.com.HospitalManagement.TypeBlood.BloodTypes;
import com.vishwjeet.com.HospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository repository;
    @Autowired
    private PatientService patientService;


    @Test
    public void testMethod() {
        // List<Patient> p2=repository.findByBornDate(LocalDate.of(1998,3,20));
//        List<Patient> p2=repository.FindAllPatient();
//       for (Patient p : p2){
//           System.out.println(p);
//       }
//
//        List<bloodGroupCountResponseEntity> bloodGroupList = repository.GroupByBloodGroupCount();
//        for (bloodGroupCountResponseEntity objects : bloodGroupList) {
//            System.out.println(objects);
//        }
////        int rowAffected = repository.UpdateNameWithId("Aamit Sharma",9L );
//        System.out.println(rowAffected);

//        Patient patient = new Patient("Vishwjeet", "vishwjeet.saroj2000@gmail.com", "M", LocalDate.
//                of(2000, 12, 20), LocalDateTime.now(), BloodTypes.B_positive);
//        Patient NewPatient = patientService.SetPatient(patient);
//        System.out.println(NewPatient);
  }
    @Test
    public void  TestDisplayPateint(){
        Patient patient = patientService.getById(9L);
        System.out.println(patient);

    }
    //@Test
//    public void deletPateint(){
//        Patient patient = patientService.DeletePateint(33L);
//        System.out.println(patient);
//    }
    @Test
    public void TestFindAllPatient(){

        List<Patient> patients = repository.findAllPateintWithAppointments();
        System.out.println(patients);
    }
}


