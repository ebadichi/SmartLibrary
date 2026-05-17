package com.example.smartlibrary;

public class Reader {
    public String id;
    public String name;
    public String phone;
    public String address;
    public int birthYear;


    public Reader() {
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public Reader(String id, String name, String phone, String address, int birthYear) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.birthYear = birthYear;
    }
}