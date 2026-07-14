package com.microservices.user_service.Curd;

import java.sql.*;

public class InsertClass {
    private final static String url="jdbc:postgresql://localhost:5432/mydb";
    private final static String root="postgres";
    private final static String password="Srihari@123";
    static String sql="INSERT INTO employee  VALUES (?,?,?)";
    public static void main(String[] args)  {
        try {
            Connection conn = DriverManager.getConnection(url, root, password);
            System.out.println("data base is connected sucessfully");
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,101);
            ps.setString(2,"kosurusrihari5@gmail.com");
            ps.setDouble(3,500);
            int rows= ps.executeUpdate();
            if(rows>0){
                System.out.println("Row is inserted sucessfully");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


}}
