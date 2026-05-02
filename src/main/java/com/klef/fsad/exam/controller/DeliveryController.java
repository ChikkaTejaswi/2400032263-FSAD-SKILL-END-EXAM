package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService service;

    // POST: Add delivery
    @PostMapping("/add")
    public Delivery addDelivery(@RequestBody Delivery delivery) {
        return service.addDelivery(delivery);
    }

    // DELETE: Delete delivery
    @DeleteMapping("/delete/{id}")
    public String deleteDelivery(@PathVariable Integer id) {
        return service.deleteDelivery(id);
    }
}