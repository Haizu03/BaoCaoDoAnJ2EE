package com.ume.petsalon.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    @Column(nullable = false)
    private String fullName;

    private String phoneNumber;
    private String avatarUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Role role = Role.CUSTOMER;

    private String gender;
    private String dateOfBirth;

    private String addressStreet;
    private String addressWard;
    private String addressDistrict;
    private String addressCity;

    @Builder.Default
    private boolean isActive = true;

    private String refreshToken;

    private String provider; // LOCAL, GOOGLE

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum Role {
        CUSTOMER, ADMIN, STAFF
    }

    // Helper for Thymeleaf
    public String getRoleDisplay() {
        return switch (role) {
            case ADMIN -> "Admin";
            case STAFF -> "Nhân viên";
            default -> "Khách hàng";
        };
    }
}
