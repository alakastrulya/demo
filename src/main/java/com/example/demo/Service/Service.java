package com.example.demo.Service;

import com.example.demo.repository.Repository;

import java.util.List;

@org.springframework.stereotype.Service


public class Service {


    private final Repository repository;


    public Service(Repository repository) {
        this.repository = repository;
    }

    public String getRById(Long id){
        return "res"+id;
    }

    public List<String> findAll() {
        return List.of("skks","msakm");
    }

    public void update() {
    }

    public void delete(Long id) {
    }

//    public String createR(String creat) {
//        if(creat!=null){
//            throw new IllegalAccessException("Error");
//        }
//
//    }
}
