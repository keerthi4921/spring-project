
package com.example.demo.controller;

import com.example.demo.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    ArrayList<Student> students = new ArrayList<>();

    public StudentController() {

        students.add(new Student(101, "Rahul", 21,
                "Male", "CSE", "rahul@gmail.com", 85.5));

        students.add(new Student(102, "Priya", 20,
                "Female", "ECE", "priya@gmail.com", 92.0));

        students.add(new Student(103, "Arjun", 22,
                "Male", "CSE", "arjun@gmail.com", 78.5));

        students.add(new Student(104, "Sneha", 21,
                "Female", "IT", "sneha@gmail.com", 88.0));
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }


    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }

        return "Student not found";
    }

    @GetMapping("/department")
    public List<Student> getByDepartment(@RequestParam String name) {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    
    @GetMapping("/search")
    public List<Student> searchByName(@RequestParam String name) {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getStudentName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }


    @GetMapping("/filter")
    public List<Student> filterByMarks(@RequestParam double minMarks) {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() > minMarks) {
                result.add(s);
            }
        }

        return result;
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }

        students.add(student);

        return "Student added successfully";
    }


    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id,
                                @RequestBody Student updatedStudent) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }


    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        for (Student s : students) {

            if (s.getStudentId() == id) {
                students.remove(s);
                return "Student deleted successfully";
            }
        }

        return "Student not found";
    }

    @GetMapping("/count")
    public int countStudents() {
        return students.size();
    }

    
    @GetMapping("/top")
    public List<Student> getTopStudents() {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() > 90) {
                result.add(s);
            }
        }

        return result;
    }

    
    @GetMapping("/highest")
    public Object getHighestMarks() {

        if (students.isEmpty()) {
            return "No students available";
        }

        Student highest = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > highest.getMarks()) {
                highest = s;
            }
        }

        return highest;
    }


    @GetMapping("/average")
    public double getAverageMarks() {

        if (students.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Student s : students) {
            total += s.getMarks();
        }

        return total / students.size();
    }
}
