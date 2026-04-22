package com.example.electricitybill.service;

import com.example.electricitybill.model.Bill;
import com.example.electricitybill.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository repository;

    public double calculateBill(int units, String type) {

        double bill;

        if(type.equalsIgnoreCase("commercial")) {
            bill = units * 10;
        } else if(units <= 100) {
            bill = 0;
        } else if(units <= 200) {
            bill = (units - 100) * 2;
        } else {
            bill = (100 * 2) + (units - 200) * 5;
        }

        Bill b = new Bill();
        b.setUnits(units);
        b.setType(type);
        b.setAmount(bill);

        repository.save(b);

        return bill;
    }

    public List<Bill> getAllBills() {
        return repository.findAll();
    }
}