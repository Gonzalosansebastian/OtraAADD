package com.gdomcasb.aad;

import com.gdomcasb.aad.application.StudentService;
import com.gdomcasb.aad.model.Student;
import com.gdomcasb.aad.util.Constant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
@Slf4j
@RequiredArgsConstructor
public class AadApplication implements CommandLineRunner {

    private final StudentService studentService;

    public static void main(String[] args) {
        SpringApplication.run(AadApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        
        Student vito = new Student(1, "John", "john@gmail.com");

        Student create = studentService.createStudent(vito);
        if (create != null) {
            log.info("Create: {}", create);
        } else {
            log.error(Constant.STUDENT_NOT_FOUND);
        }
    }
}
