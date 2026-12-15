package org.example;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnector.getConnection()) {
            Scanner scanner = new Scanner(System.in);
            OrderService orderService = new OrderService(connection);
            orderService.showAllOrders();
            System.out.print("Enter the customer id you want search orders : ");
            int customerId = scanner.nextInt();
            System.out.println("Orders from customer you searched : ");
            orderService.showOrdersByCustomerId(customerId);
        } catch (SQLException e) {
            System.out.println("connection failed." + e.getMessage());
            e.printStackTrace();
        }
    }
}
