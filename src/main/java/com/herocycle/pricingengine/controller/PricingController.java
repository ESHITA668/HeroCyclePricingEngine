package com.herocycle.pricingengine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.herocycle.pricingengine.dto.PricingRequest;
import com.herocycle.pricingengine.dto.PricingResponse;
import com.herocycle.pricingengine.entity.Part;
import com.herocycle.pricingengine.service.PricingService;

@RestController
public class PricingController {

    @Autowired
    private PricingService pricingService;


    @PostMapping("/pricing")
    public PricingResponse calculatePrice(@RequestBody PricingRequest request) {


        Part part = pricingService.getPartById(request.getPartId());

        double finalPrice = pricingService.calculateFinalPrice(part.getPrice());


        return new PricingResponse(
                part.getName(),
                part.getPrice(),
                finalPrice
        );
    }
}