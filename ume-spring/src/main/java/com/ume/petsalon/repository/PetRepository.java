package com.ume.petsalon.repository;

import com.ume.petsalon.entity.Pet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PetRepository extends JpaRepository<Pet, Long> {
    List<Pet> findByOwnerId(Long ownerId);

    @EntityGraph(attributePaths = { "owner" })
    Optional<Pet> findWithOwnerById(Long id);

    @EntityGraph(attributePaths = { "owner" })
    Page<Pet> findAll(Pageable pageable);

    @EntityGraph(attributePaths = { "owner" })
    Page<Pet> findByListingTypeNotAndIsActiveTrue(Pet.ListingType type, Pageable pageable);

    @EntityGraph(attributePaths = { "owner" })
    Page<Pet> findByListingTypeNotAndIsActiveTrueAndListingStatus(Pet.ListingType type, Pet.ListingStatus status,
            Pageable pageable);

    @EntityGraph(attributePaths = { "owner" })
    Page<Pet> findByListingStatusOrderByCreatedAtDesc(Pet.ListingStatus status, Pageable pageable);

    long countByListingStatus(Pet.ListingStatus status);

    Page<Pet> findByIsActiveTrue(Pageable pageable);

    @EntityGraph(attributePaths = { "owner" })
    List<Pet> findByTypeIgnoreCaseAndIsActiveTrueAndListingTypeNotAndListingStatus(
            String type, Pet.ListingType excludeType, Pet.ListingStatus status);
}
