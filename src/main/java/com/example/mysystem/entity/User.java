package com.example.mysystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "USERS") // Db2 中的資料表名稱
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;

    // Getters and Setters ...
}