package com.ume.petsalon.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "pets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User owner;

    @Column(nullable = false)
    private String name;

    private String type; // Dog, Cat, etc.
    private String breed;
    private Integer age;
    private String ageUnit; // months, years
    private Double weight;
    private String weightUnit;
    private String gender;
    private String color;
    private String imageUrl;

    @Column(columnDefinition = "TEXT")
    private String additionalImages; // JSON

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String listingDescription;

    @Column(columnDefinition = "TEXT")
    private String healthNotes;

    @Builder.Default
    private boolean vaccinated = false;

    private String vaccinationDetails;

    @Builder.Default
    private boolean neutered = false;

    private String microchipId;

    @Column(unique = true)
    private String qrCode;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ListingType listingType = ListingType.NONE;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ListingStatus listingStatus = ListingStatus.NONE;

    @Column(columnDefinition = "TEXT")
    private String adminFeedback;

    private BigDecimal listingPrice;
    private BigDecimal originalPrice;

    @Builder.Default
    private boolean isFeatured = false;

    @Builder.Default
    private boolean isActive = true;

    @Builder.Default
    private Integer viewCount = 0;

    private String origin;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (qrCode == null) {
            qrCode = "PET-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
    }

    public enum ListingType {
        SALE, ADOPTION, NONE
    }

    public enum ListingStatus {
        NONE, PENDING, APPROVED, REJECTED
    }

    public String getFormattedPrice() {
        return listingPrice != null ? String.format("%,.0f", listingPrice) : "0";
    }
}
