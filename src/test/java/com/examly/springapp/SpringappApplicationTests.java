package com.examly.springapp;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SpringappApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    // ===================== DAY 3 - Directory Checks =====================
    @Test @Order(1)
    void Day3_test_Controller_Directory_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/controller").isDirectory());
    }

    @Test @Order(2)
    void Day3_test_Model_Directory_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/model").isDirectory());
    }

    @Test @Order(3)
    void Day3_test_Service_Directory_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service").isDirectory());
    }

    @Test @Order(4)
    void Day3_test_Repository_Directory_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/repository").isDirectory());
    }

    // ===================== DAY 4 - Model File Checks =====================
    @Test @Order(5)
    void Day4_test_DoctorModel_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/model/Doctor.java").isFile());
    }

    @Test @Order(6)
    void Day4_test_PatientModel_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/model/Patient.java").isFile());
    }

    @Test @Order(7)
    void Day4_test_Appointment_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/model/Appointment.java").isFile());
    }

    @Test @Order(8)
    void Day4_test_MedicalRecord_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/model/MedicalRecord.java").isFile());
    }

    @Test @Order(9)
    void Day4_test_Patient_Has_Entity_Annotation() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.model.Patient");
            Class<?> annotation = Class.forName("jakarta.persistence.Entity");
            assertTrue(clazz.isAnnotationPresent((Class<? extends Annotation>) annotation),
                "❌ @Entity annotation is missing on Patient class");
        } catch (ClassNotFoundException e) {
            fail("❌ Patient class not found.");
        } catch (Exception e) {
            fail("❌ Unable to check @Entity annotation on Patient.");
        }
    }

    @Test @Order(10)
    void test_Patient_Has_Id_Annotation_On_Field() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.model.Patient");
            Class<?> idAnnotation = Class.forName("jakarta.persistence.Id");
            boolean found = false;
            for (var field : clazz.getDeclaredFields()) {
                if (field.isAnnotationPresent((Class<? extends Annotation>) idAnnotation)) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "❌ No field in Patient class is annotated with @Id");
        } catch (ClassNotFoundException e) {
            fail("❌ Patient class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @Id annotation in Patient class.");
        }
    }

    // ===================== DAY 5 - Repository Tests =====================
    @Test @Order(11)
    void Day5_test_DoctorRepository_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/repository/DoctorRepository.java").isFile());
    }

    @Test @Order(12)
    void Day5_test_PatientRepository_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/repository/PatientRepository.java").isFile());
    }

    @Test @Order(13)
    void Day5_test_AppointmentRepository_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/repository/AppointmentRepository.java").isFile());
    }

    @Test @Order(14)
    void Day5_test_MedicalRecordRepository_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/repository/MedicalRecordRepository.java").isFile());
    }

    @Test @Order(15)
    void Day5_test_DoctorRepository_Has_Repository_Annotation() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.repository.DoctorRepository");
            Class<?> annotation = Class.forName("org.springframework.stereotype.Repository");
            assertTrue(clazz.isAnnotationPresent((Class<? extends Annotation>) annotation),
                "❌ @Repository annotation is missing on DoctorRepository class");
        } catch (Exception e) { fail("❌ Unable to verify @Repository annotation on DoctorRepository."); }
    }

    @Test @Order(16)
    void Day5_test_PatientRepository_Has_Repository_Annotation() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.repository.PatientRepository");
            Class<?> annotation = Class.forName("org.springframework.stereotype.Repository");
            assertTrue(clazz.isAnnotationPresent((Class<? extends Annotation>) annotation),
                "❌ @Repository annotation is missing on PatientRepository class");
        } catch (Exception e) { fail("❌ Unable to verify @Repository annotation on PatientRepository."); }
    }

    @Test @Order(17)
    void Day5_test_AppointmentRepository_Has_Repository_Annotation() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.repository.AppointmentRepository");
            Class<?> annotation = Class.forName("org.springframework.stereotype.Repository");
            assertTrue(clazz.isAnnotationPresent((Class<? extends Annotation>) annotation),
                "❌ @Repository annotation is missing on AppointmentRepository class");
        } catch (Exception e) { fail("❌ Unable to verify @Repository annotation on AppointmentRepository."); }
    }

    @Test @Order(18)
    void Day5_test_MedicalRecordRepository_Has_Repository_Annotation() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.repository.MedicalRecordRepository");
            Class<?> annotation = Class.forName("org.springframework.stereotype.Repository");
            assertTrue(clazz.isAnnotationPresent((Class<? extends Annotation>) annotation),
                "❌ @Repository annotation is missing on MedicalRecordRepository class");
        } catch (Exception e) { fail("❌ Unable to verify @Repository annotation on MedicalRecordRepository."); }
    }

    @Test @Order(19)
    void Day5_test_AdminRepository_Has_Repository_Annotation() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.repository.AdminRepository");
            Class<?> annotation = Class.forName("org.springframework.stereotype.Repository");
            assertTrue(clazz.isAnnotationPresent((Class<? extends Annotation>) annotation),
                "❌ @Repository annotation is missing on AdminRepository class");
        } catch (Exception e) { fail("❌ Unable to verify @Repository annotation on AdminRepository."); }
    }

    // ===================== DAY 6 - Controller Tests =====================
    @Test @Order(20)
    void Day6_test_DoctorController_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/controller/DoctorController.java").isFile());
    }

    @Test @Order(21)
    void Day6_test_PatientController_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/controller/PatientController.java").isFile());
    }

    @Test @Order(22)
    void Day6_test_AppointmentController_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/controller/AppointmentController.java").isFile());
    }

    @Test @Order(23)
    void Day6_test_MedicalRecordController_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/controller/MedicalRecordController.java").isFile());
    }

    @Test @Order(24)
    void Day6_test_DoctorController_Has_RestController_Annotation() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.DoctorController");
            Class<?> annotation = Class.forName("org.springframework.web.bind.annotation.RestController");
            assertTrue(clazz.isAnnotationPresent((Class<? extends Annotation>) annotation),
                "❌ @RestController annotation is missing on DoctorController class");
        } catch (Exception e) { fail("❌ Unable to verify @RestController annotation on DoctorController."); }
    }

    @Test @Order(25)
    void Day6_test_PatientController_Has_RestController_Annotation() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.PatientController");
            Class<?> annotation = Class.forName("org.springframework.web.bind.annotation.RestController");
            assertTrue(clazz.isAnnotationPresent((Class<? extends Annotation>) annotation),
                "❌ @RestController annotation is missing on PatientController class");
        } catch (Exception e) { fail("❌ Unable to verify @RestController annotation on PatientController."); }
    }

    @Test @Order(26)
    void Day6_test_AppointmentController_Has_RestController_Annotation() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.AppointmentController");
            Class<?> annotation = Class.forName("org.springframework.web.bind.annotation.RestController");
            assertTrue(clazz.isAnnotationPresent((Class<? extends Annotation>) annotation),
                "❌ @RestController annotation is missing on AppointmentController class");
        } catch (Exception e) { fail("❌ Unable to verify @RestController annotation on AppointmentController."); }
    }

    @Test @Order(27)
    void Day6_test_MedicalRecordController_Has_RestController_Annotation() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.MedicalRecordController");
            Class<?> annotation = Class.forName("org.springframework.web.bind.annotation.RestController");
            assertTrue(clazz.isAnnotationPresent((Class<? extends Annotation>) annotation),
                "❌ @RestController annotation is missing on MedicalRecordController class");
        } catch (Exception e) { fail("❌ Unable to verify @RestController annotation on MedicalRecordController."); }
    }

    @Test @Order(28)
    void Day6_test_DoctorController_Has_PostMapping() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.DoctorController");
            Class<?> postMapping = Class.forName("org.springframework.web.bind.annotation.PostMapping");
            boolean found = false;
            for (java.lang.reflect.Method method : clazz.getDeclaredMethods()) {
                if (method.isAnnotationPresent((Class<? extends Annotation>) postMapping)) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "❌ No method with @PostMapping found in DoctorController");
        } catch (ClassNotFoundException e) {
            fail("❌ DoctorController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @PostMapping annotation in DoctorController.");
        }
    }

    @Test @Order(29)
    void Day6_test_DoctorController_Has_GetMapping() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.DoctorController");
            Class<?> getMapping = Class.forName("org.springframework.web.bind.annotation.GetMapping");
            boolean found = false;
            for (Method method : clazz.getDeclaredMethods()) {
                if (method.isAnnotationPresent((Class<? extends Annotation>) getMapping)) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "❌ No @GetMapping method found in DoctorController");
        } catch (ClassNotFoundException e) {
            fail("❌ DoctorController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @GetMapping in DoctorController.");
        }
    }

    @Test @Order(30)
    void Day6_test_DoctorController_Has_PutMapping() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.DoctorController");
            Class<?> putMapping = Class.forName("org.springframework.web.bind.annotation.PutMapping");
            boolean found = false;
            for (Method method : clazz.getDeclaredMethods()) {
                if (method.isAnnotationPresent((Class<? extends Annotation>) putMapping)) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "❌ No @PutMapping method found in DoctorController");
        } catch (ClassNotFoundException e) {
            fail("❌ DoctorController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @PutMapping in DoctorController.");
        }
    }

    @Test @Order(31)
    void Day6_test_DoctorController_Has_DeleteMapping() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.DoctorController");
            Class<?> deleteMapping = Class.forName("org.springframework.web.bind.annotation.DeleteMapping");
            boolean found = false;
            for (Method method : clazz.getDeclaredMethods()) {
                if (method.isAnnotationPresent((Class<? extends Annotation>) deleteMapping)) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "❌ No @DeleteMapping method found in DoctorController");
        } catch (ClassNotFoundException e) {
            fail("❌ DoctorController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @DeleteMapping in DoctorController.");
        }
    }

    @Test @Order(32)
    public void Day6_testCreateDoctor_NoBody_StatusBadRequest() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/doctors")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }
     
    @Test @Order(33)
    public void Day6_testGetAllDoctor_StatusNoCotent() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/doctors"))
                .andExpect(MockMvcResultMatchers.status().isNoContent());
    }

    // ===================== DAY 7 - @RequestMapping Tests =====================
    @Test @Order(35)
    void Day7_test_DoctorController_Has_RequestMapping() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.DoctorController");
            Class<?> requestMapping = Class.forName("org.springframework.web.bind.annotation.RequestMapping");
            boolean found = clazz.isAnnotationPresent((Class<? extends Annotation>) requestMapping);
            for (Method m : clazz.getDeclaredMethods()) {
                if (m.isAnnotationPresent((Class<? extends Annotation>) requestMapping)) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "❌ No @RequestMapping found on CategoryController (class or methods)");
        } catch (ClassNotFoundException e) {
            fail("❌ DoctorController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @RequestMapping in DoctorController.");
        }
    }

    @Test @Order(36)
    void Day7_test_PatientController_Has_RequestMapping() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.PatientController");
            Class<?> requestMapping = Class.forName("org.springframework.web.bind.annotation.RequestMapping");
            boolean found = clazz.isAnnotationPresent((Class<? extends Annotation>) requestMapping);
            for (Method m : clazz.getDeclaredMethods()) {
                if (m.isAnnotationPresent((Class<? extends Annotation>) requestMapping)) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "❌ No @RequestMapping found on ProductController (class or methods)");
        } catch (ClassNotFoundException e) {
            fail("❌ PatientController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @RequestMapping in PatientController.");
        }
    }

    @Test @Order(37)
    void Day7_test_AppointmentController_Has_RequestMapping() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.AppointmentController");
            Class<?> requestMapping = Class.forName("org.springframework.web.bind.annotation.RequestMapping");
            boolean found = clazz.isAnnotationPresent((Class<? extends Annotation>) requestMapping);
            for (Method m : clazz.getDeclaredMethods()) {
                if (m.isAnnotationPresent((Class<? extends Annotation>) requestMapping)) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "❌ No @RequestMapping found on AppointmentController (class or methods)");
        } catch (ClassNotFoundException e) {
            fail("❌ AppointmentController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @RequestMapping in AppointmentController.");
        }
    }

    @Test @Order(38)
    void Day7_test_MedicalRecordController_Has_RequestMapping() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.MedicalRecordController");
            Class<?> requestMapping = Class.forName("org.springframework.web.bind.annotation.RequestMapping");
            boolean found = clazz.isAnnotationPresent((Class<? extends Annotation>) requestMapping);
            for (Method m : clazz.getDeclaredMethods()) {
                if (m.isAnnotationPresent((Class<? extends Annotation>) requestMapping)) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "❌ No @RequestMapping found on MedicalRecordController (class or methods)");
        } catch (ClassNotFoundException e) {
            fail("❌ MedicalRecordController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @RequestMapping in MedicalRecordController.");
        }
    }

    @Test @Order(39)
    void Day7_test_AdminController_Has_RequestMapping() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.AdminController");
            Class<?> requestMapping = Class.forName("org.springframework.web.bind.annotation.RequestMapping");
            boolean found = clazz.isAnnotationPresent((Class<? extends Annotation>) requestMapping);
            for (Method m : clazz.getDeclaredMethods()) {
                if (m.isAnnotationPresent((Class<? extends Annotation>) requestMapping)) {
                    found = true;
                    break;
                }
            }
            assertTrue(found, "❌ No @RequestMapping found on AdminController (class or methods)");
        } catch (ClassNotFoundException e) {
            fail("❌ AdminController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @RequestMapping in AdminController.");
        }
    }

    @Test @Order(40)
    void Day7_test_DoctorController_Has_PathVariable() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.DoctorController");
            Class<?> pathVariable = Class.forName("org.springframework.web.bind.annotation.PathVariable");
            boolean found = false;
            for (Method method : clazz.getDeclaredMethods()) {
                for (Parameter param : method.getParameters()) {
                    if (param.isAnnotationPresent((Class<? extends Annotation>) pathVariable)) {
                        found = true;
                        break;
                    }
                }
                if (found) break;
            }
            assertTrue(found, "❌ No @PathVariable annotation found in any method parameter of CategoryController");
        } catch (ClassNotFoundException e) {
            fail("❌ DoctorController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @PathVariable in DoctorController.");
        }
    }

    @Test @Order(41)
    void Day7_test_PatientController_Has_PathVariable() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.controller.PatientController");
            Class<?> pathVariable = Class.forName("org.springframework.web.bind.annotation.PathVariable");
            boolean found = false;
            for (Method method : clazz.getDeclaredMethods()) {
                for (Parameter param : method.getParameters()) {
                    if (param.isAnnotationPresent((Class<? extends Annotation>) pathVariable)) {
                        found = true;
                        break;
                    }
                }
                if (found) break;
            }
            assertTrue(found, "❌ No @PathVariable found in any method parameter of ProductController");
        } catch (ClassNotFoundException e) {
            fail("❌ PatientController class not found.");
        } catch (Exception e) {
            fail("❌ Unable to verify @PathVariable in PatientController.");
        }
    }

    // ===================== DAY 8 - Service / ServiceImpl File Checks =====================
    @Test @Order(42)
    void Day8_test_DoctorService_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service/DoctorService.java").isFile());
    }

    @Test @Order(43)
    void Day8_test_PatientService_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service/PatientService.java").isFile());
    }

    @Test @Order(44)
    void Day8_test_AppointmentService_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service/AppointmentService.java").isFile());
    }

    @Test @Order(45)
    void Day8_test_MedicalRecordService_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service/MedicalRecordService.java").isFile());
    }

    @Test @Order(46)
    void Day8_test_AdminService_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service/AdminService.java").isFile());
    }

    @Test @Order(47)
    void Day8_test_DoctorServiceImpl_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service/DoctorServiceImpl.java").isFile());
    }

    @Test @Order(48)
    void Day8_test_PatientServiceImpl_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service/PatientServiceImpl.java").isFile());
    }

    @Test @Order(49)
    void Day8_test_AppointmentServiceImpl_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service/AppointmentServiceImpl.java").isFile());
    }

    @Test @Order(50)
    void Day8_test_MedicalRecordServiceImpl_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service/MedicalRecordServiceImpl.java").isFile());
    }

    @Test @Order(51)
    void Day8_test_AdminServiceImpl_File_Exists() {
        assertTrue(new File("src/main/java/com/examly/springapp/service/AdminServiceImpl.java").isFile());
    }

    // ===================== DAY 8 - DoctorController MockMvc Tests =====================
    @Test @Order(52)
    public void Day8_testAddDoctor() throws Exception {
        String requestBody = "{ \"name\": \"Dr. John\", \"specialization\": \"Cardiology\" }";
        mockMvc.perform(MockMvcRequestBuilders.post("/doctors")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Dr. John"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.specialization").value("Cardiology"))
                .andReturn();
    }

    @Test @Order(53)
    public void Day8_testGetAllDoctors() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/doctors")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].name").value("Dr. John"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].specialization").value("Cardiology"))
                .andReturn();
    }

    @Test @Order(54)
    public void Day8_testGetDoctorById() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/doctors/1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Dr. John"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.specialization").value("Cardiology"))
                .andReturn();
    }

    @Test @Order(55)
    public void Day8_testUpdateDoctor() throws Exception {
        String requestBody = "{ \"name\": \"Dr. John Doe\", \"specialization\": \"Neurology\" }";
        mockMvc.perform(MockMvcRequestBuilders.put("/doctors/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Dr. John Doe"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.specialization").value("Neurology"))
                .andReturn();
    }
}