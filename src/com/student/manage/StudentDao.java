package com.student.manage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class StudentDao {
    public static boolean insertStudentToDb(Student s){
        boolean f=false;
       try {
           Connection con =ConnectionProvider.createConnection();
           String sql="insert into students(sname,phone,scity) values(?,?,?)";
           PreparedStatement pst=con.prepareStatement(sql);
           // set the values of param
           pst.setString(1,s.getName());
           pst.setString(2,s.getPhone());
           pst.setString(3,s.getCity());
           pst.executeUpdate();
           f=true;


       } catch (Exception e) {
           e.printStackTrace();
       }
       return f;

    }
    public static boolean updateStudentToDb(Student s){
        boolean f=false;
        try {
            Connection con =ConnectionProvider.createConnection();
            String sql="UPDATE  students SET phone=?,scity=? WHERE sid=?";
            PreparedStatement pst=con.prepareStatement(sql);
            // set the values of param

            pst.setString(1,s.getPhone());
            pst.setString(2,s.getCity());
            pst.setInt(3,s.getId());
            pst.executeUpdate();
            f=true;

        }
        catch(Exception e){
            e.printStackTrace();
        }
        return f;
    }
    public static boolean deleteStudentToDb(Student s){
        boolean f=false;
        try {
            Connection con =ConnectionProvider.createConnection();
            String sql="delete from students where sid=?";
            PreparedStatement pst=con.prepareStatement(sql);
            // set the values of param
           pst.setInt(1,s.getId());
            pst.executeUpdate();
            f=true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f;
    }

    public static void display() {
        try {
            Connection con =ConnectionProvider.createConnection();
            String sql="SELECT * FROM students";
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(sql);
            while (rs.next()) {
                String sname=rs.getString("sname");
                String phone=rs.getString("phone");
                String city=rs.getString("scity");
                int id=rs.getInt("sid");
                Student s=new Student(sname,id,phone,city);
                System.out.println(s);
                System.out.println("+++++++++++++++++++++++++++++++++");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
