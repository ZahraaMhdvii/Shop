package org.example;

import java.security.SecureRandom;

public class Customer {
    private int id;
    private String name;
    private String phone;

    public Customer( String name, String phone) {
        this.id = new  SecureRandom().nextInt();
        this.name = name;
        this.phone = phone;
    }

    public int getId() {
        return id ;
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
}
