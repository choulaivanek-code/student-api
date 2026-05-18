package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    // Lister tous les étudiants
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Ajouter un étudiant
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Modifier un étudiant
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant introuvable avec l'id : " + id));

        existing.setNom(updatedStudent.getNom());
        existing.setPrenom(updatedStudent.getPrenom());
        existing.setEmail(updatedStudent.getEmail());
        existing.setFiliere(updatedStudent.getFiliere());
        existing.setNiveau(updatedStudent.getNiveau());

        return studentRepository.save(existing);
    }

    // Supprimer un étudiant
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Étudiant introuvable avec l'id : " + id);
        }
        studentRepository.deleteById(id);
    }
}
