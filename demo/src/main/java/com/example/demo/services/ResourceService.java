package com.example.demo.services;

import com.example.demo.models.Resource;
import com.example.demo.repositories.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService {
    @Autowired
    ResourceRepository resourceRepository;


    public List<Resource> getResources(){
        return resourceRepository.findAll();
    }

    public Resource createResource(Resource resource){
        return resourceRepository.save(resource);
    }


}
