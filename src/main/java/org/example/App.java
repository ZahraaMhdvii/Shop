package org.example;

import java.sql.Connection;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) {
    try(Connection connection = DatabaseConnector.getConnection()){
        OrderService orderService = new OrderService(connection);
        orderService.showAllOrders();
    }catch (SQLException e){
        System.out.println("connection failed." + e.getMessage());
        e.printStackTrace();
    }
    }
}
