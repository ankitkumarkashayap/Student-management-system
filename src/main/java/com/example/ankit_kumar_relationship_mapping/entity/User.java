package com.example.ankit_kumar_relationship_mapping.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
@Entity
@Getter
@Setter
public class User {
    @Id
    private int id;
    private String name;
    private int age;
    private long phoneNumber;
    private String address;
    private String email;
    private String password;
    private String city;




}
