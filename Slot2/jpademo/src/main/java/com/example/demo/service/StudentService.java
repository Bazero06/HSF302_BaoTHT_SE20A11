package com.example.demo.service;

import com.example.demo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void createStudent(String name, String email, int age ){
        Student s = new Student(name,email,age);
        em.persist(s);
        System.out.println("Saved with id =" + s.getId());
    }

    @Transactional()
    public void printAll(){
        em.createQuery("SELECT s From Student s ", Student.class)
                .getResultList()
                .forEach(System.out::println);

    }
    @Transactional
    public void updateStudent(Long id, String name, String email, int age) {
        Student student = em.find(Student.class, id);
        if (student != null) {
            student.setName(name);
            student.setEmail(email);
            student.setAge(age);
            System.out.println("Updated student with id =" + id);
        } else {
            System.out.println("Student not found with id =" + id);
        }
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = em.find(Student.class, id);
        if (student != null) {
            em.remove(student);
            System.out.println("Deleted student with id =" + id);
        } else {
            System.out.println("Student not found with id =" + id);
        }
    }
}
