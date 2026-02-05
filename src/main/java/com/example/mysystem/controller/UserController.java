package com.example.mysystem.controller;

import com.example.mysystem.entity.Member;
import com.example.mysystem.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
// 允許來自前端容器（Nginx）的跨域請求，M2 開發環境建議設定為 * 或特定埠號
@CrossOrigin(origins = "*") 
public class UserController {

    @Autowired
    private MemberRepository memberRepository;

    /**
     * 1. 讀取所有成員 (Read All)
     */
    @GetMapping
    public List<Member> getAllUsers() {
        return memberRepository.findAll();
    }

    /**
     * 2. 新增成員 (Create)
     */
    @PostMapping
    public Member createMember(@RequestBody Member member) {
        return memberRepository.save(member);
    }

    /**
     * 3. 修改成員項目 (Update)
     * 使用 PUT 方法，根據 ID 尋找並更新 Db2 中的資料
     */
    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id, @RequestBody Member memberDetails) {
        return memberRepository.findById(id)
            .map(member -> {
                member.setName(memberDetails.getName());
                member.setEmail(memberDetails.getEmail());
                Member updatedMember = memberRepository.save(member);
                return ResponseEntity.ok(updatedMember);
            })
            .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 4. 刪除成員 (Delete)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id) {
        return memberRepository.findById(id)
            .map(member -> {
                memberRepository.delete(member);
                return ResponseEntity.ok().<Void>build();
            })
            .orElse(ResponseEntity.notFound().build());
    }
}