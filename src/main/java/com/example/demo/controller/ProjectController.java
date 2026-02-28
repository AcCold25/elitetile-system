package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.ProjectRequest;

@RestController
@RequestMapping("/api/v1/projects")
// This allows your HTML file (the frontend) to talk to your Java server
@CrossOrigin(origins = "*") 
public class ProjectController {

    @PostMapping("/register")
    public ResponseEntity<String> registerProject(@RequestBody ProjectRequest request) {
        
        // This is where you would normally save to a database or send an email
        System.out.println("--- New Consultation Request ---");
        System.out.println("Client: " + request.getFullName());
        System.out.println("Email: " + request.getEmail());
        System.out.println("Area: " + request.getSqft());
        System.out.println("Service: " + request.getServiceType());
        System.out.println("Vision: " + request.getVision());
        
        return ResponseEntity.ok("Data received successfully on the Java Server!");
    }
}
