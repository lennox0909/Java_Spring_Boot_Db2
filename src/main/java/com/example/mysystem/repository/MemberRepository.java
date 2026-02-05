package com.example.mysystem.repository;

import com.example.mysystem.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    // Spring 會自動實作 findAll(), save(), findById() 等功能
}