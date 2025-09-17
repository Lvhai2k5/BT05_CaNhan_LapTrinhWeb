package com.example.app.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    private String fullname;

    private String phone;

    @Column(name = "image_path")
    private String imagePath;

    // ===== Constructors =====
    public User() {}

    public User(String username, String fullname, String phone, String imagePath) {
        this.username = username;
        this.fullname = fullname;
        this.phone = phone;
        this.imagePath = imagePath;
        this.password = "123456"; 
    }

    // ===== Getters & Setters =====
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullname() {
        return fullname;
    }
    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getImagePath() {
        return imagePath;
    }
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    // Alias để JSP dùng ${user.image}
    public String getImage() {
        return imagePath;
    }
    public void setImage(String image) {
        this.imagePath = image;
    }
}
