package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Shipment;

public interface ShipmentService 
{
    String addShipment(Shipment shipment);

    String updateShipment(Long shipmentId, Shipment shipment);
}
