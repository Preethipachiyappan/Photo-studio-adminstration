package com.example.demo.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.repository.ServiceRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StudioServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    public List<com.example.demo.model.Service> getAllServices() {
        return serviceRepository.findAll();
    }

    public Optional<com.example.demo.model.Service> getServiceById(Long id) {
        return serviceRepository.findById(id);
    }

    public com.example.demo.model.Service saveService(com.example.demo.model.Service service) {
        return serviceRepository.save(service);
    }

    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }
}
