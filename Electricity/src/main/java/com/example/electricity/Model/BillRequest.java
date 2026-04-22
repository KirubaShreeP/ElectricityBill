package com.example.electricitybill.model;

public class BillRequest {
    private int units;
    private String type;

    public int getUnits() { return units; }
    public void setUnits(int units) { this.units = units; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}