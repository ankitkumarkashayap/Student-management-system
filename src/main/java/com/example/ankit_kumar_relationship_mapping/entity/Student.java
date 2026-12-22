package com.example.ankit_kumar_relationship_mapping.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Student {

    @Id
    private  int id;
    private int roll;
    private String name;
    private long phoneNumber;


}
