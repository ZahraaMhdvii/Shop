package org.example;

import java.sql.*;

public class OrderService {
    private Connection connection;

    public OrderService(Connection connection) {
        this.connection = connection;
    }

    public void showAllOrders() throws SQLException {
        String showOrdersInfo = "SELECT * FROM orders INNER JOIN customer ON customer.id = orders.customer_id";
        PreparedStatement preparedStatement = connection.prepareStatement(showOrdersInfo);
        ResultSet resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            int orderId = resultSet.getInt("id");
            String productName = resultSet.getNString("product_name");
            Date date = resultSet.getDate("date");
            int customerId = resultSet.getInt("customer_id");
            String customerName = resultSet.getNString("name");
            String phoneNumber = resultSet.getNString("phone");
            System.out.println("OrderId : " + orderId + "," + "Product name : " + productName + "," + "Order date : " + date + "," + "Customer id : " + customerId + "," + "Customer name : " + customerName + "," + "Phone number " + phoneNumber );

        }
    }
}
