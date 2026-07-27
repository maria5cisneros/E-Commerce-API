package com.luciacisneros.ecommerce_identity_service;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {

    public static void main(String[] args) throws Exception {

        String url = "jdbc:postgresql://localhost:5433/identity_db";

        Connection connection = DriverManager.getConnection(
                url,
                "identity_user",
                "identity_password"
        );

        System.out.println("CONNECTED!");
        connection.close();
    }
}