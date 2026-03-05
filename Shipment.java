package com.shipment.model;

public class Shipment {

    private int shipmentId;
    private String sender;
    private String receiver;
    private String origin;
    private String destination;

    public Shipment() {}

    public Shipment(String sender, String receiver, String origin, String destination) {
        this.sender = sender;
        this.receiver = receiver;
        this.origin = origin;
        this.destination = destination;
    }

    public Shipment(int shipmentId, String sender, String receiver, String origin, String destination) {
        this.shipmentId = shipmentId;
        this.sender = sender;
        this.receiver = receiver;
        this.origin = origin;
        this.destination = destination;
    }

    public int getShipmentId() { return shipmentId; }
    public void setShipmentId(int shipmentId) { this.shipmentId = shipmentId; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
}