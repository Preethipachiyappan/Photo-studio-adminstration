package com.example.demo.controller;

import com.example.demo.model.Service;
import com.example.demo.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/services")
@CrossOrigin(origins = "*")
public class ServiceController {

    @Autowired
    private ServiceRepository serviceRepository;

    @GetMapping
    public ResponseEntity<List<Service>> getAllServices() {
        List<Service> services = serviceRepository.findAll();
        
        // If no services exist, create sample services
        if (services.isEmpty()) {
            createSampleServices();
            services = serviceRepository.findAll();
        }
        
        return ResponseEntity.ok(services);
    }

    @PostMapping
    public ResponseEntity<Service> addService(@RequestBody Service service) {
        Service savedService = serviceRepository.save(service);
        return ResponseEntity.ok(savedService);
    }

    private void createSampleServices() {
        Service service1 = Service.builder()
            .name("Portrait Photography")
            .description("Professional portrait sessions for individuals and families with studio lighting and professional editing")
            .price(new BigDecimal("150.00"))
            .imageUrl("https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=400&h=300&fit=crop&crop=face")
            .build();
        
        Service service2 = Service.builder()
            .name("Event Photography")
            .description("Corporate events, parties, and special occasions with comprehensive coverage")
            .price(new BigDecimal("200.00"))
            .imageUrl("https://images.unsplash.com/photo-1511795409834-ef04bbd61622?w=400&h=300&fit=crop")
            .build();
        
        Service service3 = Service.builder()
            .name("Product Photography")
            .description("High-quality product images for businesses with professional lighting and editing")
            .price(new BigDecimal("100.00"))
            .imageUrl("https://images.unsplash.com/photo-1441986300917-64674bd600d8?w=400&h=300&fit=crop")
            .build();
        
        Service service4 = Service.builder()
            .name("Fashion Photography")
            .description("Professional fashion shoots with creative concepts, styling, and high-end editing")
            .price(new BigDecimal("300.00"))
            .imageUrl("https://images.unsplash.com/photo-1445205170230-053b83016050?w=400&h=300&fit=crop")
            .build();
        
        Service service5 = Service.builder()
            .name("Lifestyle Photography")
            .description("Natural, candid lifestyle sessions capturing authentic moments and stories")
            .price(new BigDecimal("180.00"))
            .imageUrl("https://images.unsplash.com/photo-1513475382585-d06e58bcb0e0?w=400&h=300&fit=crop")
            .build();
        
        Service service6 = Service.builder()
            .name("Commercial Photography")
            .description("Business and commercial photography for marketing, advertising, and corporate use")
            .price(new BigDecimal("250.00"))
            .imageUrl("https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400&h=300&fit=crop")
            .build();
        
        Service service7 = Service.builder()
            .name("Creative/Artistic Photography")
            .description("Unique artistic photography with creative concepts, props, and artistic editing")
            .price(new BigDecimal("220.00"))
            .imageUrl("https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=400&h=300&fit=crop")
            .build();
        
        Service service8 = Service.builder()
            .name("Specialized Photography")
            .description("Custom photography services including aerial, underwater, and specialized techniques")
            .price(new BigDecimal("400.00"))
            .imageUrl("https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=400&h=300&fit=crop")
            .build();

        serviceRepository.save(service1);
        serviceRepository.save(service2);
        serviceRepository.save(service3);
        serviceRepository.save(service4);
        serviceRepository.save(service5);
        serviceRepository.save(service6);
        serviceRepository.save(service7);
        serviceRepository.save(service8);
    }
}
