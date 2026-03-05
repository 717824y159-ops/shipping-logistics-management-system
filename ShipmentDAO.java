package com.shipment.dao;

import java.util.List;
import com.shipment.model.Shipment;

public interface ShipmentDAO {
    void addShipment(Shipment shipment);
    List<Shipment> getAllShipments();
    Shipment getShipmentById(int id);
    void updateShipment(Shipment shipment);
    void deleteShipment(int id);
    List<Shipment> searchShipment(String keyword);
}