package com.microservices.user_service.Curd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Update {
    private final static  String url="jdbc:postgresql://localhost:5432/mydb";
    private final static  String root="postgres";
    private final static String password="Srihari@123";
    private final static String query="UPDATE employee SET email=? where id=?";
    public static void main(String[] args) throws SQLException {
        Connection conn= DriverManager.getConnection(url,root,password);
        PreparedStatement ps =conn.prepareStatement(query);

       ps.setString(1,"kosurusrihari5@gmail.com");
        ps.setInt(2,101);

        ps.executeUpdate();
    }
}
