package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name="groups")
@NoArgsConstructor
@AllArgsConstructor
public class Group {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;

    @Column(name="groupName",nullable = false,length=10)
    private String groupName;

    @Column(name="faculty",nullable = false)
    private Faculty faculty;

    @OneToMany(mappedBy="group", fetch = FetchType.EAGER,cascade = CascadeType.ALL) // нужно сослаться на уже настроенную связь
    private List<Student> students;



}
