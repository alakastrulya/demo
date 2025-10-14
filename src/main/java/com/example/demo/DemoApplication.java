package com.example.demo;

import com.example.demo.model.Faculty;
import com.example.demo.model.Group;
import com.example.demo.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static com.example.demo.model.Faculty.IT;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);

//        Group group = new Group("555", Faculty.IT);

//        Student student = new Student(55,"name","lastname");

//        student.setGroup(group);
    }

}
