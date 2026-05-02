package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "shipment_table")
public class Shipment 
{
    @Id
    @Column(name = "shipment_id", nullable = false)
    private Long shipmentId;

    @Column(nullable = false)
    private String name;

    private LocalDate date;

    private String status;

    private String sourceLocation;

    private String destinationLocation;

    private double weight;

    private String receiverName;

    public Shipment() 
    {
    }

    public Shipment(Long shipmentId, String name, LocalDate date, String status,
                    String sourceLocation, String destinationLocation,
                    double weight, String receiverName) 
    {
        this.shipmentId = shipmentId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.sourceLocation = sourceLocation;
        this.destinationLocation = destinationLocation;
        this.weight = weight;
        this.receiverName = receiverName;
    }

    public Long getShipmentId() 
    {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) 
    {
        this.shipmentId = shipmentId;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public LocalDate getDate() 
    {
        return date;
    }

    public void setDate(LocalDate date) 
    {
        this.date = date;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getSourceLocation() 
    {
        return sourceLocation;
    }

    public void setSourceLocation(String sourceLocation) 
    {
        this.sourceLocation = sourceLocation;
    }

    public String getDestinationLocation() 
    {
        return destinationLocation;
    }

    public void setDestinationLocation(String destinationLocation) 
    {
        this.destinationLocation = destinationLocation;
    }

    public double getWeight() 
    {
        return weight;
    }

    public void setWeight(double weight) 
    {
        this.weight = weight;
    }

    public String getReceiverName() 
    {
        return receiverName;
    }

    public void setReceiverName(String receiverName) 
    {
        this.receiverName = receiverName;
    }
}
