package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository repository;

    public Delivery addDelivery(Delivery delivery) {
        if (delivery.getId() == null) {
            throw new RuntimeException("Delivery ID must not be null");
        }
        return repository.save(delivery);
    }

    public String deleteDelivery(Integer id) {
        Optional<Delivery> delivery = repository.findById(id);
        if (delivery.isPresent()) {
            repository.deleteById(id);
            return "Delivery deleted successfully";
        } else {
            return "Delivery not found";
        }
    }
}