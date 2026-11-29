package com.likelion.project1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class User implements UserDetails {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length=32, updatable = false) @NotBlank 
    private String username;
    @Column(nullable = false, length=255) @NotBlank 
    private String password;
    @Column(nullable = false, length=32) @NotBlank 
    private String nickname;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;    

    @PrePersist void onCreate() {
        this.createdAt =
        this.updatedAt =
        LocalDateTime.now();
    }
    @PreUpdate void onUpdate(){
        this.updatedAt = LocalDateTime.now();
    }

    public void update(String password, String nickname){
        this.password = password;
        this.nickname = nickname;
    }

    public boolean isEnabled(){
        return deletedAt == null;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }
}
