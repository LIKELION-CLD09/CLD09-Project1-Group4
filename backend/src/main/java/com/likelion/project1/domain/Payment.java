package com.likelion.project1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDateTime;

import com.likelion.project1.common.Category;
import com.likelion.project1.dto.PostPaymentRequest;

@Entity
@Table(name = "payments")
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false) @NotBlank 
    private Category category;

    @Column
    private String title;

    @Column(nullable = false) @NotBlank 
    private Long amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false) @NotBlank 
    private User user;

    @Column(nullable = false) @NotBlank 
    private LocalDateTime spentDate;
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    @Column
    private LocalDateTime deletedAt;    

    @PrePersist void onCreate() {
        this.createdAt =
        this.updatedAt =
        LocalDateTime.now();
    }
    @PreUpdate void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }

    public void update(PostPaymentRequest request){
        this.category = request.category();
        this.title = request.title();
        this.spentDate = request.spentDate();
        this.amount = request.amount();
    }
    public boolean isDeleted() {
        return !(this.deletedAt == null);
    }
}
