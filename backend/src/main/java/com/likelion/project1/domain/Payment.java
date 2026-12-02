package com.likelion.project1.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.likelion.project1.dto.PutPaymentRequest;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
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

    public void update(PutPaymentRequest request){
        this.title = request.title();
        this.title = request.title();
        this.spentDate = request.date();
        this.amount = request.amount();
    }

    private Payment(Category category, String title,
                    Long amount, LocalDateTime spentDate){
        this.category=category;
        this.title=title;
        this.amount=amount;
        this.spentDate=spentDate;
    }

}
