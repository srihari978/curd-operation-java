package com.microservices.user_service.Curd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteRecord {
    private final static String url="jdbc:postgresql://localhost:5432/mydb";
    private final static String root="postgres";
    private final static String password="Srihari@123";
    static String query="DELETE From employee where id=?";
    public static void main(String[] args){
        try{
            Connection conn= DriverManager.getConnection(url,root,password);
            PreparedStatement ps= conn.prepareStatement(query);
            ps.setInt(1,101);
            int row=ps.executeUpdate();

            if(row>0){
                System.out.println("deleted");
            }
            else {
                System.out.println("Record not found");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
