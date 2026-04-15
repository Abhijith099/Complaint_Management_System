package com.complaint.model;

import java.sql.Timestamp;

public class User {
    // ✅ fields declared correctly
    private int id;
    private String name;       // ✅ String not Strin
    private String email;      // ✅ String not Strin
    private String password;
    private String role;       // ✅ role field added
    private Timestamp createdAt; // ✅ createdAt not createdAT

    // ✅ no User object inside class!

    public User() {
    }

    public User(String name, String email, String password) { // ✅ String not Strig/Strin
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = "USER"; // ✅ uppercase USER
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Timestamp getCreatedAt() { return createdAt; } // ✅ createdAt matches field
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}