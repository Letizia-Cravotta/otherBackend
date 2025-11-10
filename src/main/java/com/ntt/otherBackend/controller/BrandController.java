package com.ntt.otherBackend.controller;

import com.ntt.otherBackend.service.CarBrandServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BrandController {

    @Autowired
    private CarBrandServiceImpl carBrandService;

    @GetMapping("/greet")
    public String greet() {
        return "Greetings from Other Backend!";
    }

    @GetMapping("/brands")
    public ResponseEntity<String> getAllBrands() {
        return ResponseEntity.ok("List of car brands from CorporationInfoService: " + carBrandService.getAllBrands());
    }

}
