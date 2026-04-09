package com.ume.petsalon.repository;

import com.ume.petsalon.entity.ServiceEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
    @EntityGraph(attributePaths = { "category" })
    List<ServiceEntity> findAll();

    @EntityGraph(attributePaths = { "category" })
    List<ServiceEntity> findByIsActiveTrue();

    List<ServiceEntity> findByCategoryIdAndIsActiveTrue(Long categoryId);

    @EntityGraph(attributePaths = { "category" })
    List<ServiceEntity> findByIsFeaturedTrueAndIsActiveTrue();
}
