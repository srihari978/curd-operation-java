package com.microservices.user_service.Curd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
    // loading the driver Optimal
    // create a connection
    private static final String url="jdbc:postgresql://localhost:5432/mydb";
    private static final String root="postgres";
    private static final String password="Srihari@123";
    static String query = """
                CREATE TABLE IF NOT EXISTS employee (
                    id INT PRIMARY KEY,
                    name VARCHAR(100) NOT NULL,
                    email VARCHAR(100) UNIQUE,
                    salary DOUBLE PRECISION
                )
                """;
    public static void main(String[] args){
        try {
            Connection conn= DriverManager.getConnection(url,root,password);
            System.out.println("Connectd susefully");
            Statement smt=conn.createStatement();
            smt.execute(query);
            System.out.print("Table created sucessfully");
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}
