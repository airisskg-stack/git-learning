package com.abdimalikov.testtask.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Table(name = "employees")
public class Users {

    public Users(String name, String surname, String email, String urlImage, String status) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.urlImage = urlImage;
        this.status = status;
    }

    public Users() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id",nullable = false,unique = true)
    private  int id;
    @Column(name="name",nullable = false)
    private  String name;
    @Column(name="surname",nullable = false)
    private String surname;
    @Column(name="email",nullable = false ,unique = true)
    private String email;
    @Column(name="url_name",nullable = false)
    private String urlImage;
    @Column(name="status",nullable = false)
    private String status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUrlImage() {
        return urlImage;
    }

    public void setUrlImage(String urlImage) {
        this.urlImage = urlImage;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
