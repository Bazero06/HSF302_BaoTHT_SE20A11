package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.demo.service.StudentService;

@SpringBootApplication
public class JpademoApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpademoApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(StudentService service) {
        return args -> {
            service.createStudent("Nguyễn Văn A", "a@fpt.edu.vn", 20);
            service.createStudent("Trần Thị B", "b@fpt.edu.vn", 21);

            System.out.println("\n--- Dữ liệu ban đầu ---");
            service.printAll();

            System.out.println("\n--- Update và Delete  ---");
            service.updateStudent(1L, "Nguyễn Văn A (Đã sửa)", "a_new@fpt.edu.vn", 99);
            service.deleteStudent(2L);

            System.out.println("\n--- Dữ liệu sau khi Update và Delete ---");
            service.printAll();
        };
    }
}
