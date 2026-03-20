package com.courier;

import com.courier.dao.CourierDAO;
import com.courier.model.Courier;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CourierDAO dao = new CourierDAO();

        while (true) {
            System.out.println("\n--- Courier Tracking System ---");
            System.out.println("1. Add Courier");
            System.out.println("2. Update Status");
            System.out.println("3. Track Courier");
            System.out.println("4. View All Couriers");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    Courier c = new Courier();

                    System.out.print("Tracking ID: ");
                    c.setTrackingId(sc.nextLine());

                    System.out.print("Sender Name: ");
                    c.setSenderName(sc.nextLine());

                    System.out.print("Receiver Name: ");
                    c.setReceiverName(sc.nextLine());

                    c.setStatus("Dispatched");

                    System.out.print("Current Location: ");
                    c.setCurrentLocation(sc.nextLine());

                    dao.addCourier(c);
                    break;

                case 2:
                    System.out.print("Tracking ID: ");
                    String id = sc.nextLine();

                    System.out.print("New Status: ");
                    String status = sc.nextLine();

                    System.out.print("Current Location: ");
                    String location = sc.nextLine();

                    dao.updateStatus(id, status, location);
                    break;

                case 3:
                    System.out.print("Enter Tracking ID: ");
                    Courier courier = dao.getCourier(sc.nextLine());

                    if (courier != null) {
                        System.out.println("Sender: " + courier.getSenderName());
                        System.out.println("Receiver: " + courier.getReceiverName());
                        System.out.println("Status: " + courier.getStatus());
                        System.out.println("Location: " + courier.getCurrentLocation());
                    } else {
                        System.out.println("Courier not found!");
                    }
                    break;

                case 4:
                    List<Courier> list = dao.getAllCouriers();

                    for (Courier co : list) {
                        System.out.println("\nTracking ID: " + co.getTrackingId());
                        System.out.println("Sender: " + co.getSenderName());
                        System.out.println("Receiver: " + co.getReceiverName());
                        System.out.println("Status: " + co.getStatus());
                        System.out.println("Location: " + co.getCurrentLocation());
                    }
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}