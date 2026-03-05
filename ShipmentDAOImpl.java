package com.shipment.dao;

import java.sql.*;
import java.util.*;
import com.shipment.model.Shipment;
import com.shipment.util.DBConnection;

public class ShipmentDAOImpl implements ShipmentDAO {

    Connection con = DBConnection.getConnection();

    public void addShipment(Shipment s) {
        try {
            String sql = "INSERT INTO shipment(sender,receiver,origin,destination) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getSender());
            ps.setString(2, s.getReceiver());
            ps.setString(3, s.getOrigin());
            ps.setString(4, s.getDestination());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Shipment> getAllShipments() {
        List<Shipment> list = new ArrayList<>();
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM shipment");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Shipment(
                        rs.getInt("shipmentid"),
                        rs.getString("sender"),
                        rs.getString("receiver"),
                        rs.getString("origin"),
                        rs.getString("destination")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public Shipment getShipmentById(int id) {
        Shipment s = null;
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM shipment WHERE shipmentid=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                s = new Shipment(
                        rs.getInt("shipmentid"),
                        rs.getString("sender"),
                        rs.getString("receiver"),
                        rs.getString("origin"),
                        rs.getString("destination")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return s;
    }

    public void updateShipment(Shipment s) {
        try {
            String sql = "UPDATE shipment SET sender=?,receiver=?,origin=?,destination=? WHERE shipmentid=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getSender());
            ps.setString(2, s.getReceiver());
            ps.setString(3, s.getOrigin());
            ps.setString(4, s.getDestination());
            ps.setInt(5, s.getShipmentId());
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void deleteShipment(int id) {
        try {
            PreparedStatement ps = con.prepareStatement("DELETE FROM shipment WHERE shipmentid=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Shipment> searchShipment(String keyword) {
        List<Shipment> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM shipment WHERE sender LIKE ? OR receiver LIKE ? OR origin LIKE ? OR destination LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            String key = "%" + keyword + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            ps.setString(4, key);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Shipment(
                        rs.getInt("shipmentid"),
                        rs.getString("sender"),
                        rs.getString("receiver"),
                        rs.getString("origin"),
                        rs.getString("destination")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}