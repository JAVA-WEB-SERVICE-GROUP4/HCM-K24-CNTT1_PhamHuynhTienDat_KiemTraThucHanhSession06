package com.k24.demohcmk24cntt1_phamhuynhtiendat_kiemtrathuchanhsession06.controller;




import com.k24.demohcmk24cntt1_phamhuynhtiendat_kiemtrathuchanhsession06.entity.Student;
import com.k24.demohcmk24cntt1_phamhuynhtiendat_kiemtrathuchanhsession06.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        student.setId(null);
        Student savedStudent = studentRepository.save(student);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        return studentRepository.findById(id)
                .map(student -> {
                    student.setFullName(studentDetails.getFullName());
                    student.setEmail(studentDetails.getEmail());
                    student.setGpa(studentDetails.getGpa());
                    return ResponseEntity.ok(studentRepository.save(student));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Student> partialUpdateStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return studentRepository.findById(id)
                .map(student -> {
                    updates.forEach((key, value) -> {
                        switch (key) {
                            case "fullName":
                                student.setFullName((String) value);
                                break;
                            case "email":
                                student.setEmail((String) value);
                                break;
                            case "gpa":
                                student.setGpa(Double.valueOf(value.toString()));
                                break;
                        }
                    });
                    return ResponseEntity.ok(studentRepository.save(student));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
