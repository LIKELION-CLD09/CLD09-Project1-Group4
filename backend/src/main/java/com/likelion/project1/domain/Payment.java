package com.likelion.project1.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;

import com.likelion.project1.dto.PaymentCreateRequest;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@SQLRestriction("deleted_at IS NULL")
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

    @Column(nullable = false)
    private Long userId;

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
    public void update(PaymentCreateRequest request){
        this.title = request.title();
        this.category = request.category();
        this.spentDate = request.spentDate();
        this.amount = request.amount();
    }

    public void delete(){
        this.deletedAt = LocalDateTime.now();
    }
}
