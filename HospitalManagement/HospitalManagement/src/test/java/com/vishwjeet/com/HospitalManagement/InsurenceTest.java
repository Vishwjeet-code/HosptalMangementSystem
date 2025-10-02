package com.vishwjeet.com.HospitalManagement;

import com.vishwjeet.com.HospitalManagement.Entity.Appointment;
import com.vishwjeet.com.HospitalManagement.Entity.Patient;
import com.vishwjeet.com.HospitalManagement.Entity.insurance;
import com.vishwjeet.com.HospitalManagement.Repository.AppointmentRepository;
import com.vishwjeet.com.HospitalManagement.Repository.PatientRepository;
import com.vishwjeet.com.HospitalManagement.service.AppointmentService;
import com.vishwjeet.com.HospitalManagement.service.InsurenceService;
import com.vishwjeet.com.HospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsurenceTest {

    @Autowired
    private InsurenceService insurenceService;
   @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private PatientService patientService;

    // @Test
//    public void TestInsurence(){
//        insurance insurance = new insurance("123plcy", LocalDate.of(2013,11,24),
//                "HDFC", LocalDateTime.now());
//
//         Patient patient = insurenceService.AssignInsurenceIntoPateint(insurance,9l);
//        System.out.println(patient);
//      @Test
//    public  void  TestCreatAppoitment(){
////        Appointment appointment = new Appointment(LocalDateTime.of(2025,1,1,13,24),"Canser");
////        Appointment appointment1 = appointmentService.CreatNewAppoitment(appointment, 11l,2l);
////        System.out.println(appointment1);
//
//          Appointment appointment = appointmentRepository.findById(1l).orElseThrow();
//          var appointment1 = appointmentService.ReAssignAppoitmentToAnotherDoctor( appointment.getId(),3l);
//          System.out.println(appointment1);
//        }

//    }
    @Test
    public  void TestDisaccociateInsureneceFromPateint(){
        Patient updatepateint = insurenceService.disaccociateInsurenceFromPatient(9l);
        Patient updatedpateient =patientService.getById(9l);
        System.out.println(updatedpateient);

    }
    @Test public  void CreateAppointment(){
//        Appointment appointment1 = new Appointment(LocalDateTime.of
//                (2025,11,22,3,15),"Headeach");
//        Appointment appointment2 = new Appointment(LocalDateTime.of
//                (2025,10,11,4,16),"Canser");
        Appointment appointment3 = new Appointment(LocalDateTime.of
                (2025,12,14,5,36),"lungs Problem");

//        Appointment oneappointment = appointmentService.CReatNewAppoitment(appointment1,33L,2L);
//        System.out.println(oneappointment);
//        Appointment towappointment = appointmentService.CReatNewAppoitment(appointment2,33L,1L);
//        System.out.println(towappointment);
        Appointment thirdappointment = appointmentService.CReatNewAppoitment(appointment3,33L,3L);
        System.out.println(thirdappointment);


    }
}