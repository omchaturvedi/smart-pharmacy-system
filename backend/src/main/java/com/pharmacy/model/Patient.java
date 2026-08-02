package com.pharmacy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "patients")
@PrimaryKeyJoinColumn(name = "id")
public class Patient extends User {

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false, length = 10)
    private String gender;

    @Column(nullable = false, length = 255)
    private String address;

    // Constructors
    public Patient() {
        super();
    }

    public Patient(String username, String password, String name, String email, String contact,
                   Integer age, String gender, String address) {
        super(username, password, name, email, contact, UserRole.PATIENT);
        this.age = age;
        this.gender = gender;
        this.address = address;
    }

    // Getters and Setters (Encapsulation)
    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
