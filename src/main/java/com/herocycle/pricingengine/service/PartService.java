package com.herocycle.pricingengine.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.herocycle.pricingengine.entity.Part;
import com.herocycle.pricingengine.exception.PartNotFoundException;
import com.herocycle.pricingengine.repository.PartRepository;

@Service
public class PartService {

    @Autowired
    private PartRepository repository;

    public Part savePart(Part part) {
        return repository.save(part);
    }

    public List<Part> getAllParts() {
        return repository.findAll();
    }

    public Part updatePart(Integer id, Part updatedPart) {

        Part existingPart = repository.findById(id)
                .orElseThrow(() -> 
                new PartNotFoundException("Part not found with id : " + id));

        existingPart.setName(updatedPart.getName());
        existingPart.setCategory(updatedPart.getCategory());
        existingPart.setPrice(updatedPart.getPrice());

        return repository.save(existingPart);
    }

    public void deletePart(Integer id) {

        if (!repository.existsById(id)) {
            throw new PartNotFoundException("Part not found with id : " + id);
        }

        repository.deleteById(id);
    }
}