package com.student.manage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Start {
    public static void main(String[] args) throws IOException {
        System.out.println("welcome to student management system application");
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        while(true){
            System.out.println("PRESS 1 TO ADD STUDENT ");
            System.out.println("PRESS 2 TO UPDATE STUDENT ");
            System.out.println("PRESS 3 TO DELETE STUDENT ");
            System.out.println("PRESS 4 TO see all STUDENTs ");
            System.out.println("PRESS 5 TO EXIT ");
            int c=Integer.parseInt(br.readLine());
            if(c==1){
                // add student code
                System.out.println("Enter student Name");
                String name=br.readLine();
                System.out.println("Enter student phone number");
                String phone=br.readLine();
                System.out.println("Enter student city");
                String city=br.readLine();
                // create student object to store student
                Student s=new Student(name,phone,city);
                boolean ans=StudentDao.insertStudentToDb(s);
                if(ans==true){
                    System.out.println("student is added successfully");
                }else {
                    System.out.println("something went wrong try again");
                }

            }else if(c==2){
                System.out.println("enter student id to update");
                int id=Integer.parseInt(br.readLine());
                System.out.println("enter student phone number to update");
                String phone=br.readLine();
                System.out.println("enter student city to update");
                String city=br.readLine();
                Student student=new Student(id,phone,city);
                boolean ans=StudentDao.updateStudentToDb(student);
                if(ans==true){
                    System.out.println("student is updated successfully");
                }
                else {
                    System.out.println("something went wrong try again");
                }
            }
            else if(c==3){
                // delete student code
                System.out.println("enter student id to delete");
                int id=Integer.parseInt(br.readLine());
                Student s=new Student(id);
                boolean ans=StudentDao.deleteStudentToDb(s);
                if(ans==true){
                    System.out.println("student is deleted successfully");
                }
                else {
                    System.out.println("something went wrong try again");
                }
            }else if(c==4){
                // display student
                StudentDao.display();
            } else if (c==5) {
                break;
            }
             else{
                System.out.println("Invalid input");
            }
        }
        System.out.println("Thank you for using student management system");
    }
}
