package com.tnsif.PlacementManagement.controller;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.tnsif.PlacementManagement.entity.Student;
import com.tnsif.PlacementManagement.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    // ✅ POST mapping for adding new student
    @PostMapping("/add")
    public String addStudent(@RequestBody Student student) {
        service.save(student);
        return "Student added successfully!";
    }

    // ✅ GET all students
    @GetMapping("/all")
    public List<Student> listAll() {
        return service.listAll();
    }

    // ✅ GET by id
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Integer id) {
        return service.get(id);
    }

    // ✅ DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        service.delete(id);
        return "Student deleted successfully!";
    }

    // ✅ UPDATE
    @PutMapping("/update")
    public String updateStudent(@RequestBody Student student) {
        service.update(student);
        return "Student updated successfully!";
    }
}
