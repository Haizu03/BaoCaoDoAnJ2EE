package com.ume.petsalon.repository;

import com.ume.petsalon.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySlug(String slug);

    @EntityGraph(attributePaths = { "category", "brand" })
    Optional<Product> findWithDetailsById(Long id);

    @EntityGraph(attributePaths = { "category", "brand" })
    Page<Product> findByIsActiveTrue(Pageable pageable);

    @EntityGraph(attributePaths = { "category", "brand" })
    Page<Product> findByCategoryIdAndIsActiveTrue(Long categoryId, Pageable pageable);

    @EntityGraph(attributePaths = { "category", "brand" })
    Page<Product> findByBrandIdAndIsActiveTrue(Long brandId, Pageable pageable);

    @EntityGraph(attributePaths = { "category", "brand" })
    List<Product> findByIsFeaturedTrueAndIsActiveTrue();

    Page<Product> findByNameContainingIgnoreCaseAndIsActiveTrue(String name, Pageable pageable);

    @EntityGraph(attributePaths = { "category", "brand" })
    @Query("SELECT p FROM Product p WHERE p.isActive = true AND " +
            "(:categoryId IS NULL OR p.category.id = :categoryId) AND " +
            "(:brandId IS NULL OR p.brand.id = :brandId) AND " +
            "(:keyword IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Product> searchProducts(Long categoryId, Long brandId, String keyword, Pageable pageable);
}
