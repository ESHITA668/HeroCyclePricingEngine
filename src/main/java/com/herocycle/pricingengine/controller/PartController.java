package com.herocycle.pricingengine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.herocycle.pricingengine.entity.Part;
import com.herocycle.pricingengine.service.PartService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/parts")
public class PartController {

    @Autowired
    private PartService service;

    @PostMapping
    public Part savePart(@Valid @RequestBody Part part) {
        return service.savePart(part);
    }

    @GetMapping
    public List<Part> getAllParts() {
        return service.getAllParts();
    }

    @PutMapping("/{id}")
    public Part updatePart(@PathVariable Integer id,
                           @Valid @RequestBody Part part) {

        return service.updatePart(id, part);
    }

    @DeleteMapping("/{id}")
    public String deletePart(@PathVariable Integer id) {

        service.deletePart(id);

        return "Part deleted successfully";
    }
}