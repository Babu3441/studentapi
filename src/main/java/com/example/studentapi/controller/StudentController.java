package com.example.studentapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.http.ResponseEntity;
import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {

        return repo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(()
                        -> ResponseEntity.status(404)
                        .body("Student not found with id: " + id)
                );
    }

    @GetMapping
    public List<Student>
            getAllStudents() {
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<?>
            addStudent(@RequestBody Student s) {
        return ResponseEntity.ok(repo.save(s));
    }

    // @GetMapping("/add")
    // public String addByUrl(@RequestParam String name,@RequestParam String email) {
    //     Student s = new Student();
    //     s.setName(name);
    //     s.setEmail(email);
    //     repo.save(s);
    //     // return "Added: " + name;
    //  return "Added: " + name + " with email: " + email;
    // }
    @GetMapping("/add")
    public String addByUrl(@RequestParam("name") String name,
            @RequestParam("email") String email) {

        System.out.println("NAME=" + name + " EMAIL=" + email);

        Student s = new Student();
        s.setName(name);
        s.setEmail(email);

        repo.save(s);

        return "Added: " + name + " with email: " + email;
    }

    @PutMapping("/{id}")
    public Student
            updateStudent(@PathVariable int id, @RequestBody Student newData) {
        Student s
                = repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        s.setName(newData.getName());
        s.setEmail(newData.getEmail());
        return repo.save(s);
    }

    @DeleteMapping("/{id}")
    public String
            deleteStudent(@PathVariable int id) {
        repo.deleteById(id);
        return "Deleted id:  " + id;
    }

    @GetMapping("/search")
    public List<Student> searchByName(@RequestParam String name) {
        return repo.findByName(name);

    }

}
