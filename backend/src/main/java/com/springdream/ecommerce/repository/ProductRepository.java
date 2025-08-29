package com.springdream.ecommerce.repository;

import com.springdream.ecommerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryIdAndIsActiveTrue(Long categoryId);

    List<Product> findByIsMockupTrueAndIsActiveTrue();

    List<Product> findByIsMockupFalseAndIsActiveTrue();

    Optional<Product> findBySlug(String slug);

    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId AND p.isMockup = :isMockup AND p.isActive = true")
    List<Product> findByCategoryAndMockupStatus(@Param("categoryId") Long categoryId, @Param("isMockup") Boolean isMockup);

    @Query("SELECT p FROM Product p WHERE p.title LIKE %:title% AND p.isActive = true")
    List<Product> findByTitleContainingIgnoreCase(@Param("title") String title);

    boolean existsBySlug(String slug);
}