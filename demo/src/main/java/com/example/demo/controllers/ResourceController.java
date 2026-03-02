package com.example.demo.controllers;

import com.example.demo.models.Author;
import com.example.demo.models.Resource;
import com.example.demo.models.Vedio;
import com.example.demo.services.ResourceService;
import jakarta.annotation.Resources;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/resource")
public class ResourceController {
    @Autowired
    ResourceService resourceService;
    @PostMapping()
    public ResponseEntity<Resource>createResource(@RequestBody Resource resource){
        Resource saved = resourceService.createResource(resource);
        return ResponseEntity.ok(saved);

    }
    @GetMapping()
    public ResponseEntity<List<Resource>>  getAllResources(){
    return ResponseEntity.ok(resourceService.getResources());

    }
}
