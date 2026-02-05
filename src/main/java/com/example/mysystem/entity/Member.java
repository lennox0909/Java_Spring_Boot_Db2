package com.example.mysystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MEMBERS")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String email;

    // 給 JPA 使用的空構造函數
    public Member() {}

    public Member(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getter 與 Setter
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}