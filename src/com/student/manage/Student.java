package com.student.manage;

public class Student {
    private String name;
    private int id;
    private String phone;
    private String city;
    public Student(String name, int id, String phone, String city) {
        this.name = name;
        this.id = id;
        this.phone = phone;
        this.city = city;
    }

    public Student(int id) {
        this.id = id;
    }

    public Student(int id, String phone, String city) {
        this.id = id;
        this.phone = phone;
        this.city = city;
    }

    public Student(String name, String phone, String city) {
        this.name = name;
        this.phone = phone;
        this.city = city;
    }

    public Student() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", phone='" + phone + '\'' +
                ", city='" + city + '\'' +
                '}';
    }

}
