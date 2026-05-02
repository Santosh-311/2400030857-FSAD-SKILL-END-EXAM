package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentServiceImpl implements ShipmentService 
{
    @Autowired
    private ShipmentRepository shipmentRepository;

    @Override
    public String addShipment(Shipment shipment) 
    {
        if (shipment.getShipmentId() == null) 
        {
            return "Shipment ID must not be null";
        }

        if (shipmentRepository.existsById(shipment.getShipmentId())) 
        {
            return "Shipment ID already exists";
        }

        shipmentRepository.save(shipment);
        return "Shipment Added Successfully";
    }

    @Override
    public String updateShipment(Long shipmentId, Shipment shipment) 
    {
        Optional<Shipment> optionalShipment = shipmentRepository.findById(shipmentId);

        if (optionalShipment.isPresent()) 
        {
            Shipment existingShipment = optionalShipment.get();

            existingShipment.setName(shipment.getName());
            existingShipment.setDate(shipment.getDate());
            existingShipment.setStatus(shipment.getStatus());
            existingShipment.setSourceLocation(shipment.getSourceLocation());
            existingShipment.setDestinationLocation(shipment.getDestinationLocation());
            existingShipment.setWeight(shipment.getWeight());
            existingShipment.setReceiverName(shipment.getReceiverName());

            shipmentRepository.save(existingShipment);

            return "Shipment Updated Successfully";
        } 
        else 
        {
            return "Shipment ID Not Found";
        }
    }
}
