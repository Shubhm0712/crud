package com.crud.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Userss") // Avoid using "Use" (it's a SQL keyword)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String rollno;
    private String password;

    // Constructors
    public User() {}

    public User(Long id, String username, String rollno, String password) {
        this.id = id;
        this.username = username;
        this.rollno = rollno;
        this.password = password;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getRollno() { return rollno; }
    public void setRollno(String rollno) { this.rollno = rollno; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
