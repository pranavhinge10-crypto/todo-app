package com.app.todoapp.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data //combination of multiple annotation such as getter setter to string method
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) //auto generate ID field
    private Long id;
    private String title;
    private boolean completed;
}
