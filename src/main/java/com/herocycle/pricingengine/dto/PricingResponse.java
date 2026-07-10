package com.herocycle.pricingengine.dto;

public class PricingResponse {

    private String partName;
    private double basePrice;
    private double finalPrice;

    public PricingResponse(String partName, double basePrice, double finalPrice) {
        this.partName = partName;
        this.basePrice = basePrice;
        this.finalPrice = finalPrice;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice;
    }
}