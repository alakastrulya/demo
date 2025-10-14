package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="students")
public class Student {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;

    @Column(name="age",nullable=false)
    private int age;
    private String name;
    private String lastname;

    @ManyToOne(fetch=FetchType.EAGER)
    @JoinColumn(name = "group_id") //так как она зависимая сущность,
    // в таблице студентс создается дополнительная колонка
    private Group group;

//    public Student(int age, String name, String lastname) {
//
//
//    }
}
