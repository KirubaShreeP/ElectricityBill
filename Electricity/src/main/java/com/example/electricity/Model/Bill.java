package com.example.electricitybill.model;

import jakarta.persistence.*;

@Entity
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int units;
    private String type;
    private double amount;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUnits() { return units; }
    public void setUnits(int units) { this.units = units; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}