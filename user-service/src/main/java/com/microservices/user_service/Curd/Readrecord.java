package com.microservices.user_service.Curd;

import java.sql.*;

public class Readrecord {
    private final static String url="jdbc:postgresql://localhost:5432/mydb";
    private final static String root="postgres";
    private final static String password="Srihari@123";
   static String query="SELECT * FROM employee";
    public static void main(String[] args){

        try{
            Connection conn= DriverManager.getConnection(url,root,password);
            PreparedStatement ps=conn.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                int id=rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                double salary = rs.getDouble("salary");
                System.out.printf("%-5d %-15s %-25s %-10.2f%n",
                        id, name, email, salary);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
