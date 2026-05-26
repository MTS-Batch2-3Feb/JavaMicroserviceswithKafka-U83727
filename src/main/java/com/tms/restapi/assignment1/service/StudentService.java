package com.tms.restapi.assignment1.service;

import com.tms.restapi.assignment1.entity.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Student Service Layer
 * Business Logic for Student Management
 */
@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public StudentService() {
        // Initialize with sample data
        students.add(Student.builder()
                .id(idGenerator.getAndIncrement())
                .name("John Doe")
                .course("Computer Science")
                .marks(85)
                .build());
        students.add(Student.builder()
                .id(idGenerator.getAndIncrement())
                .name("Jane Smith")
                .course("Mathematics")
                .marks(92)
                .build());
        students.add(Student.builder()
                .id(idGenerator.getAndIncrement())
                .name("Bob Johnson")
                .course("Physics")
                .marks(78)
                .build());
    }

    /**
     * Add new student
     */
    public Student addStudent(Student student) {
        student.setId(idGenerator.getAndIncrement());
        students.add(student);
        return student;
    }

    /**
     * Get all students
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Get student by ID
     */
    public Optional<Student> getStudentById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst();
    }

    /**
     * Update student
     */
    public Optional<Student> updateStudent(Long id, Student updatedStudent) {
        Optional<Student> existingStudent = getStudentById(id);
        
        if (existingStudent.isPresent()) {
            Student student = existingStudent.get();
            student.setName(updatedStudent.getName());
            student.setCourse(updatedStudent.getCourse());
            student.setMarks(updatedStudent.getMarks());
            return Optional.of(student);
        }
        
        return Optional.empty();
    }

    /**
     * Delete student
     */
    public boolean deleteStudent(Long id) {
        return students.removeIf(student -> student.getId().equals(id));
    }

    /**
     * Get total student count
     */
    public long getStudentCount() {
        return students.size();
    }

    /**
     * Get students by course
     */
    public List<Student> getStudentsByCourse(String course) {
        return students.stream()
                .filter(student -> student.getCourse().equalsIgnoreCase(course))
                .toList();
    }

    /**
     * Get average marks
     */
    public double getAverageMarks() {
        return students.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0.0);
    }
}
