package com.example.demo.controller;


import com.example.demo.Service.Service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/reservation")
public class Controller {

    private final Service service;

    public Controller(Service service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public String getById(@PathVariable("id") Long id){
        return service.getRById(id);
    }

//    @GetMapping()
//    public ResponseEntity<List<String>> getAll(){
//        return service.findAll();
//    }

//    @PostMapping
//    public ResponseEntity<String> create(
//            @RequestBody String creat
//            //реквестБади говорит ему что нужно
//            // взять из тела запроса
//    ){
//        return service.createR(creat);
//
//    }

//    @PutMapping("/{id}")
//    public ResponseEntity<String> update(
//            @PathVariable("id") Long id,
//            @RequestBody String creat
//    ){
//
//       String updated = service.update(id,creat);
//       return ResponseEntity.ok(updated);
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable("id") Long id

    ){
         service.delete(id);
        return ResponseEntity.ok().build();


    }

}
