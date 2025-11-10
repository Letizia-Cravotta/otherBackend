package com.ntt.otherBackend.service;

import com.ntt.otherBackend.repository.CarBrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CarBrandServiceImpl implements CarBrandService {

    @Autowired
    private CarBrandRepository carBrandRepository;

    @Override
    public String getAllBrands() {
        return carBrandRepository.findAll().toString();
    }
}
