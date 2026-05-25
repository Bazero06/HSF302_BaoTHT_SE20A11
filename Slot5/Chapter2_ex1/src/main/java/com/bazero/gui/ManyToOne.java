package com.bazero.gui;

import com.bazero.configs.AppConfig;
import com.bazero.pojos.Student;
import com.bazero.services.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ManyToOne {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService myService = context.getBean(StudentService.class);
        Student st = new Student("Lam", "Nguyen", 8);
        myService.save(st);
    }

}
