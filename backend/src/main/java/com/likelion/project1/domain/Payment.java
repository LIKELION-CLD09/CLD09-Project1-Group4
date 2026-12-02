package com.likelion.project1.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.likelion.project1.dto.PutPaymentRequest;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Column(length = 32)
    private String title;

    @Column(nullable = false)
    private Long amount;

//    TODO: user 생성 후 주석 해제
//    @Column(nullable = false)
//    private Long userId;

    @Column(nullable = false)
    private LocalDateTime spentDate;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @Column
    private LocalDateTime deletedAt;

    // TODO: 코드 리팩토링 때 수정 (PUT 메서드)
    public void update(PutPaymentRequest request){
        this.title = request.title();
        this.title = request.title();
        this.spentDate = request.date();
        this.amount = request.amount();
    }

    public void delete(){
        this.deletedAt = LocalDateTime.now();
    }
}
