package com.herocycle.pricingengine.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.herocycle.pricingengine.entity.Part;

public interface PartRepository extends JpaRepository<Part, Integer> {

}