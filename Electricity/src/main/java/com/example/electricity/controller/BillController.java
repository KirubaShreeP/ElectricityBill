package com.example.electricitybill.controller;

import com.example.electricitybill.model.Bill;
import com.example.electricitybill.model.BillRequest;
import com.example.electricitybill.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService service;

    @PostMapping("/calculate")
    public double calculate(@RequestBody BillRequest request) {
        return service.calculateBill(
                request.getUnits(),
                request.getType()
        );
    }

    @GetMapping("/all")
    public List<Bill> getAll() {
        return service.getAllBills();
    }
}