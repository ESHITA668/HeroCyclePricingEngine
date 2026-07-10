package com.herocycle.pricingengine.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.herocycle.pricingengine.entity.Part;
import com.herocycle.pricingengine.repository.PartRepository;

@Service
public class PricingService {

    @Autowired
    private PartRepository repository;


    public double calculateFinalPrice(double price) {

        double tax = price * 0.10;
        double discount = price * 0.05;

        return price + tax - discount;
    }


    public Part getPartById(Integer id) {

        return repository.findById(id)
                .orElseThrow(() -> 
                new RuntimeException("Part not found"));
    }
}