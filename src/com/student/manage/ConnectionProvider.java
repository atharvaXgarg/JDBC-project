package com.student.manage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionProvider {
    static Connection con = null;
    public static  Connection createConnection(){

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con= DriverManager.getConnection("jdbc:mysql://localhost:3306/student_manage","root","<Enter your own password>");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
