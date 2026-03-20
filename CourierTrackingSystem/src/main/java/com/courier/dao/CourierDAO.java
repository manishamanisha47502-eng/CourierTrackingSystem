package com.courier.dao;

import com.courier.model.Courier;
import com.courier.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourierDAO {

    public void addCourier(Courier courier) {
        String sql = "INSERT INTO couriers (tracking_id, sender_name, receiver_name, status, current_location) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, courier.getTrackingId());
            ps.setString(2, courier.getSenderName());
            ps.setString(3, courier.getReceiverName());
            ps.setString(4, courier.getStatus());
            ps.setString(5, courier.getCurrentLocation());

            ps.executeUpdate();
            System.out.println("Courier added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStatus(String trackingId, String status, String location) {
        String sql = "UPDATE couriers SET status=?, current_location=? WHERE tracking_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, location);
            ps.setString(3, trackingId);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Status updated!");
            else
                System.out.println("Tracking ID not found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Courier getCourier(String trackingId) {
        String sql = "SELECT * FROM couriers WHERE tracking_id=?";
        Courier courier = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, trackingId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                courier = new Courier();
                courier.setTrackingId(rs.getString("tracking_id"));
                courier.setSenderName(rs.getString("sender_name"));
                courier.setReceiverName(rs.getString("receiver_name"));
                courier.setStatus(rs.getString("status"));
                courier.setCurrentLocation(rs.getString("current_location"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return courier;
    }

    public List<Courier> getAllCouriers() {
        List<Courier> list = new ArrayList<>();
        String sql = "SELECT * FROM couriers";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Courier c = new Courier();
                c.setTrackingId(rs.getString("tracking_id"));
                c.setSenderName(rs.getString("sender_name"));
                c.setReceiverName(rs.getString("receiver_name"));
                c.setStatus(rs.getString("status"));
                c.setCurrentLocation(rs.getString("current_location"));

                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}